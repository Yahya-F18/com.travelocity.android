package hn2;

import a00.GuestImageButton;
import a00.GuestImages;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import dn2.AbstractC22780c1;
import du3.C23268a;
import hn2.C32495y0;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;
import p607t1.C71323b;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ul2.C75957a;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: ProductReviewsListPhotoGallery.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldn2/c1$a;", "interaction", "Lkotlin/Function0;", "", "onCloseClicked", "h", "(Landroidx/compose/ui/Modifier;Ldn2/c1$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "", "previousShownItemIndex", "latestShownItemIndex", "o", "(Ltz2/v;IILdn2/c1$a;)V", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "maxTotalLines", "Landroidx/compose/ui/graphics/Color;", "selectedColor", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/pager/PagerState;IJLandroidx/compose/runtime/a;II)V", "itemIndex", "totalItems", "totalIndicators", "p", "(III)I", "Ll2/n;", "offset", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hn2.y0 */
/* loaded from: classes2.dex */
public final class C32495y0 {

    /* compiled from: ProductReviewsListPhotoGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hn2.y0$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f122163d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f122164e;

        /* renamed from: f */
        public final /* synthetic */ long f122165f;

        public a(int i14, PagerState pagerState, long j14) {
            this.f122163d = i14;
            this.f122164e = pagerState;
            this.f122165f = j14;
        }

        /* renamed from: h */
        private static final long m96181h(InterfaceC53426d3<C42765n> interfaceC53426d3) {
            return interfaceC53426d3.getValue().getPackedValue();
        }

        /* renamed from: i */
        public static final C42765n m96182i(InterfaceC53426d3 interfaceC53426d3, InterfaceC42755d offset) {
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            return C42765n.m134802b(m96181h(interfaceC53426d3));
        }

        /* renamed from: g */
        public final void m96183g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1219953428, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.PagerLines.<anonymous> (ProductReviewsListPhotoGallery.kt:169)");
            }
            float fMo7530f = BoxWithConstraints.mo7530f() / this.f122163d;
            final InterfaceC53426d3<C42765n> interfaceC53426d3M240892f = C76886c.m240892f(C42766o.m134819a((int) (C32495y0.m96179p(this.f122164e.getCurrentPage(), this.f122164e.getPageCount(), this.f122163d) * fMo7530f * ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).getDensity()), 0), C76914j.m240974n(0, 0, null, 7, null), "offset", null, interfaceC3048a, 432, 8);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-730472899);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M240892f);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hn2.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32495y0.a.m96182i(interfaceC53426d3M240892f, (InterfaceC42755d) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7557A = C2043r1.m7557A(C2066z0.m7642c(companion, (Function1) objMo12199O), C42759h.m134762p(fMo7530f));
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2809s0.m11172a(C3519q2.m15206a(C1998d1.m7352o(modifierM7557A, 0.0f, c18518c.m48215N4(interfaceC3048a, i16), 0.0f, c18518c.m48444q4(interfaceC3048a, i16), 5, null), "CAROUSEL_BOTTOM_LINE"), this.f122165f, c18518c.m48388j4(interfaceC3048a, i16), 0.0f, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m96183g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsListPhotoGallery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewsListPhotoGalleryKt$ProductReviewsListPhotoGallery$1", m123675f = "ProductReviewsListPhotoGallery.kt", m123676l = {71}, m123677m = "invokeSuspend")
    /* renamed from: hn2.y0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f122166d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f122167e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f122168f;

        /* renamed from: g */
        public final /* synthetic */ Ref.IntRef f122169g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC22780c1.a f122170h;

        /* compiled from: ProductReviewsListPhotoGallery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hn2.y0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f122171d;

            /* renamed from: e */
            public final /* synthetic */ Ref.IntRef f122172e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC22780c1.a f122173f;

            public a(InterfaceC74590v interfaceC74590v, Ref.IntRef intRef, AbstractC22780c1.a aVar) {
                this.f122171d = interfaceC74590v;
                this.f122172e = intRef;
                this.f122173f = aVar;
            }

            /* renamed from: a */
            public final Object m96185a(int i14, Continuation<? super Unit> continuation) {
                C32495y0.m96178o(this.f122171d, this.f122172e.f160326d, i14, this.f122173f);
                this.f122172e.f160326d = i14;
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m96185a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PagerState pagerState, InterfaceC74590v interfaceC74590v, Ref.IntRef intRef, AbstractC22780c1.a aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f122167e = pagerState;
            this.f122168f = interfaceC74590v;
            this.f122169g = intRef;
            this.f122170h = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f122167e, this.f122168f, this.f122169g, this.f122170h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f122166d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final PagerState pagerState = this.f122167e;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: hn2.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(pagerState.getCurrentPage());
                    }
                }));
                a aVar = new a(this.f122168f, this.f122169g, this.f122170h);
                this.f122166d = 1;
                if (interfaceC5604iM25707t.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsListPhotoGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hn2.y0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f122174d;

        /* renamed from: e */
        public final /* synthetic */ List<GuestImages.Item> f122175e;

        /* compiled from: ProductReviewsListPhotoGallery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hn2.y0$c$a */
        public static final class a implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<GuestImages.Item> f122176d;

            public a(List<GuestImages.Item> list) {
                this.f122176d = list;
            }

            /* renamed from: a */
            public final void m96187a(InterfaceC2296u HorizontalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                GuestImages.Image image;
                Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1096527181, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewsListPhotoGallery.<anonymous>.<anonymous>.<anonymous> (ProductReviewsListPhotoGallery.kt:108)");
                }
                GuestImages.Item item = (GuestImages.Item) CollectionsKt.m123365x0(this.f122176d, i14);
                Image image2 = (item == null || (image = item.getImage()) == null) ? null : image.getImage();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "GuestPhoto_" + i14);
                EnumC62199a enumC62199a = EnumC62199a.f247575l;
                String strM120541e = image2 != null ? image2.m120541e() : null;
                String str = strM120541e == null ? "" : strM120541e;
                EnumC62201c enumC62201c = EnumC62201c.f247587e;
                String strM120543g = image2 != null ? image2.m120543g() : null;
                C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g == null ? "" : strM120543g, false, null, false, 14, null), modifierM15206a, str, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8096);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m96187a(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        public c(PagerState pagerState, List<GuestImages.Item> list) {
            this.f122174d = pagerState;
            this.f122175e = list;
        }

        /* renamed from: a */
        public final void m96186a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(859971035, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewsListPhotoGallery.<anonymous> (ProductReviewsListPhotoGallery.kt:101)");
            }
            InterfaceC3070c interfaceC3070cM12800c = InterfaceC3070c.INSTANCE.m12800c();
            PagerState pagerState = this.f122174d;
            List<GuestImages.Item> list = this.f122175e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12800c, false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2287l.m8566a(pagerState, C3519q2.m15206a(C2043r1.m7569d(companion, 0.0f, 1, null), "CAROUSEL"), null, null, 0, 0.0f, null, null, false, false, null, null, null, C76975c.m241308e(-1096527181, true, new a(list), interfaceC3048a, 54), interfaceC3048a, 48, 3072, 8188);
            C32495y0.m96169f(pagerState, 0, C71323b.m223039a(C18515R.color.accent__1__100, interfaceC3048a, 0), interfaceC3048a, 0, 2);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m96186a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cd  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m96169f(final androidx.compose.foundation.pager.PagerState r13, int r14, long r15, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hn2.C32495y0.m96169f(androidx.compose.foundation.pager.PagerState, int, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m96170g(PagerState pagerState, int i14, long j14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m96169f(pagerState, i14, j14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m96171h(Modifier modifier, final AbstractC22780c1.a aVar, @NotNull final Function0<Unit> onCloseClicked, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        GuestImages.Carousel photos;
        final List<GuestImages.Item> listM47b;
        final Modifier modifier3;
        final AbstractC22780c1.a aVar2 = aVar;
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(362477489);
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
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(aVar2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCloseClicked) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(362477489, i16, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewsListPhotoGallery (ProductReviewsListPhotoGallery.kt:58)");
            }
            if (aVar2 == null || (photos = aVar2.getPhotos()) == null || (listM47b = photos.m47b()) == null) {
                final Modifier modifier5 = modifier4;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hn2.s0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32495y0.m96172i(modifier5, aVar, onCloseClicked, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int index = aVar2.getIndex();
            interfaceC3048aMo12172C.mo12271u(-1723811599);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM47b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hn2.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C32495y0.m96173j(listM47b));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            PagerState pagerStateM8532k = C2275a0.m8532k(index, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 2);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.f160326d = aVar2.getIndex();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            aVar2 = aVar;
            C90423g0.m167427g(pagerStateM8532k, new b(pagerStateM8532k, interfaceC74590vM234673a, intRef, aVar, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1723788766);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hn2.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32495y0.m96174k(onCloseClicked, interfaceC74590vM234673a, aVar2, intRef);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            modifier3 = modifier4;
            C87006f.m273045c(new AbstractC7990d.f("", function0, null, null, null, null, false, C76975c.m241308e(859971035, true, new c(pagerStateM8532k, listM47b), interfaceC3048aMo12172C, 54), 60, null), false, C3519q2.m15206a(modifier4, "Dialog"), null, new C3632f(false, false, false, 1, (DefaultConstructorMarker) null), function0, interfaceC3048aMo12172C, AbstractC7990d.f.f41048q | 221232, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hn2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32495y0.m96175l(modifier3, aVar2, onCloseClicked, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m96172i(Modifier modifier, AbstractC22780c1.a aVar, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96171h(modifier, aVar, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final int m96173j(List list) {
        return list.size();
    }

    /* renamed from: k */
    public static final Unit m96174k(Function0 function0, InterfaceC74590v interfaceC74590v, AbstractC22780c1.a aVar, Ref.IntRef intRef) {
        function0.invoke();
        C75957a.m237973d(interfaceC74590v, null, aVar.getPhotos().getCloseAnalytics(), intRef.f160326d + 1, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m96175l(Modifier modifier, AbstractC22780c1.a aVar, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96171h(modifier, aVar, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m96178o(InterfaceC74590v interfaceC74590v, int i14, int i15, AbstractC22780c1.a aVar) {
        GuestImageButton guestImageButton;
        GuestImageButton guestImageButton2;
        if (i14 == i15) {
            return;
        }
        String analytics = null;
        if (i14 > i15) {
            GuestImages.PreviousButton previousButton = aVar.getPhotos().getPreviousButton();
            if (previousButton != null && (guestImageButton2 = previousButton.getGuestImageButton()) != null) {
                analytics = guestImageButton2.getAnalytics();
            }
        } else {
            GuestImages.NextButton nextButton = aVar.getPhotos().getNextButton();
            if (nextButton != null && (guestImageButton = nextButton.getGuestImageButton()) != null) {
                analytics = guestImageButton.getAnalytics();
            }
        }
        C75957a.m237971b(interfaceC74590v, analytics, i15 + 1, null, "guest_photos_image", 8, null);
    }

    /* renamed from: p */
    public static final int m96179p(int i14, int i15, int i16) {
        if (i15 > i16) {
            int iFloor = (int) Math.floor(i16 / 2.0d);
            boolean z14 = i16 % 2 == 0;
            if (i14 >= iFloor) {
                return i14 >= i15 - iFloor ? i14 - (i15 - i16) : (!z14 || i14 >= ((int) Math.floor(((double) i15) / 2.0d))) ? iFloor : iFloor - 1;
            }
        }
        return i14;
    }
}
