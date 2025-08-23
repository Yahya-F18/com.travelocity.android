package cn2;

import a00.GuestImageButton;
import a00.GuestImages;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import cn2.C8417q;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsHeading;
import gm2.NavigationIconData;
import gm2.OpenGallerySignalData;
import gm2.OpenSingleImageData;
import gm2.ProductGalleryOpenImageSignal;
import gm2.ProductGalleryOpenSignal;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import yl2.C85702b;

/* compiled from: GuestImages.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "La00/f;", "guestImages", "Ll2/h;", "carouselHorizontalPadding", "", "isOverlay", "", "t", "(Landroidx/compose/ui/Modifier;La00/f;FZLandroidx/compose/runtime/a;II)V", "u", "(La00/f;Landroidx/compose/runtime/a;I)V", "", "La00/f$e;", "items", "", "currentIndex", "p", "(La00/f;Ljava/util/List;IZLandroidx/compose/runtime/a;I)V", "A", "(La00/f;ZLandroidx/compose/runtime/a;I)V", "La00/a;", "guestImagesLink", "E", "(La00/a;ZLandroidx/compose/runtime/a;I)V", "Lnd3/t;", "K", "(Z)Lnd3/t;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cn2.q */
/* loaded from: classes2.dex */
public final class C8417q {

    /* compiled from: GuestImages.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.guestimages.GuestImagesKt$GuestImages$2$1", m123675f = "GuestImages.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: cn2.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f42970d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f42971e;

        /* renamed from: f */
        public final /* synthetic */ Ref.IntRef f42972f;

        /* renamed from: g */
        public final /* synthetic */ GuestImages f42973g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f42974h;

        /* compiled from: GuestImages.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cn2.q$a$a, reason: collision with other inner class name */
        public static final class C89360a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.IntRef f42975d;

            /* renamed from: e */
            public final /* synthetic */ GuestImages f42976e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f42977f;

            public C89360a(Ref.IntRef intRef, GuestImages guestImages, InterfaceC74590v interfaceC74590v) {
                this.f42975d = intRef;
                this.f42976e = guestImages;
                this.f42977f = interfaceC74590v;
            }

            /* renamed from: a */
            public final Object m34342a(int i14, Continuation<? super Unit> continuation) {
                GuestImageButton guestImageButton;
                GuestImageButton guestImageButton2;
                int i15 = this.f42975d.f160326d;
                if (i15 == i14) {
                    return Unit.f159932a;
                }
                String analytics = null;
                if (i15 > i14) {
                    GuestImages.PreviousButton previousButton = this.f42976e.getCarousel().getPreviousButton();
                    if (previousButton != null && (guestImageButton2 = previousButton.getGuestImageButton()) != null) {
                        analytics = guestImageButton2.getAnalytics();
                    }
                } else {
                    GuestImages.NextButton nextButton = this.f42976e.getCarousel().getNextButton();
                    if (nextButton != null && (guestImageButton = nextButton.getGuestImageButton()) != null) {
                        analytics = guestImageButton.getAnalytics();
                    }
                }
                C8418r.m34344a(this.f42977f, analytics, i14);
                this.f42975d.f160326d = i14;
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m34342a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyListState lazyListState, Ref.IntRef intRef, GuestImages guestImages, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f42971e = lazyListState;
            this.f42972f = intRef;
            this.f42973g = guestImages;
            this.f42974h = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final int m34341n(LazyListState lazyListState) {
            return lazyListState.m7712n();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f42971e, this.f42972f, this.f42973g, this.f42974h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f42970d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f42971e;
                InterfaceC5604i interfaceC5604iM25705r = C5608k.m25705r(C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: cn2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C8417q.a.m34341n(lazyListState));
                    }
                })), 1000L);
                C89360a c89360a = new C89360a(this.f42972f, this.f42973g, this.f42974h);
                this.f42970d = 1;
                if (interfaceC5604iM25705r.collect(c89360a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GuestImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cn2.q$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GuestImages f42978d;

        /* renamed from: e */
        public final /* synthetic */ List<GuestImages.Item> f42979e;

        /* renamed from: f */
        public final /* synthetic */ boolean f42980f;

        public b(GuestImages guestImages, List<GuestImages.Item> list, boolean z14) {
            this.f42978d = guestImages;
            this.f42979e = list;
            this.f42980f = z14;
        }

        /* renamed from: a */
        public final void m34343a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(143072641, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.guestimages.GuestImages.<anonymous>.<anonymous> (GuestImages.kt:120)");
            }
            C8417q.m34329p(this.f42978d, this.f42979e, i14, this.f42980f, interfaceC3048a, (i15 << 3) & 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m34343a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m34303A(final GuestImages guestImages, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final GuestImages.Scrim scrim;
        GuestImages.Text text;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1770725833);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(guestImages) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1770725833, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.guestimages.Scrim (GuestImages.kt:210)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            GuestImages.Carousel carousel = guestImages.getCarousel();
            String text2 = null;
            final GuestImages.Scrim scrim2 = carousel != null ? carousel.getScrim() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7571f(companion, 0.0f, 1, null), C18516a.f60310a.m46966In(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), "SCRIM_CONTAINER");
            interfaceC3048aMo12172C.mo12271u(1632667478);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(scrim2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: cn2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8417q.m34304B(scrim2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(1632674420);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(guestImages) | interfaceC3048aMo12172C.mo12268t(scrim2) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                scrim = scrim2;
                Function0 function0 = new Function0() { // from class: cn2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8417q.m34305C(interfaceC74590vM234673a, guestImages, scrim, z14, interfaceC77835d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O2 = function0;
            } else {
                scrim = scrim2;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM241495c, false, null, null, (Function0) objMo12199O2, 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierM15206a2 = C3519q2.m15206a(C2024l.f10204a.mo7508d(companion, companion2.m12802e()), "SCRIM_SEE_ALL_TEXT");
            if (scrim != null && (text = scrim.getText()) != null) {
                text2 = text.getText();
            }
            if (text2 == null) {
                text2 = "";
            }
            C18465v0.m46468a(text2, new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cn2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8417q.m34306D(guestImages, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m34304B(GuestImages.Scrim scrim, InterfaceC77038w clearAndSetSemantics) {
        GuestImages.Text text;
        GuestImages.Text text2;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String text3 = null;
        String accessibility = (scrim == null || (text2 = scrim.getText()) == null) ? null : text2.getAccessibility();
        if (scrim != null && (text = scrim.getText()) != null) {
            text3 = text.getText();
        }
        if (text3 == null) {
            text3 = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, C85702b.m269157a(accessibility, text3));
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m34305C(InterfaceC74590v interfaceC74590v, GuestImages guestImages, GuestImages.Scrim scrim, boolean z14, InterfaceC77835d interfaceC77835d) {
        GuestImages.Icon icon;
        GuestImages.Scrim scrim2;
        GuestImages.Carousel carousel = guestImages.getCarousel();
        C8418r.m34347d(interfaceC74590v, (carousel == null || (scrim2 = carousel.getScrim()) == null) ? null : scrim2.getAnalytics());
        String description = (scrim == null || (icon = scrim.getIcon()) == null) ? null : icon.getDescription();
        if (description == null) {
            description = "";
        }
        interfaceC77835d.publish(new ProductGalleryOpenSignal(null, new OpenGallerySignalData("Guest photos", new NavigationIconData(description, m34313K(z14))), 1, null));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m34306D(GuestImages guestImages, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34303A(guestImages, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m34307E(final GuestImageButton guestImageButton, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1548838152);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(guestImageButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1548838152, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.guestimages.SeeAllGuestImagesLink (GuestImages.kt:259)");
            }
            if (guestImageButton == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cn2.k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C8417q.m34308F(guestImageButton, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            String primary = guestImageButton.getButton().getPrimary();
            final String str = (primary == null || StringsKt.m130339n0(primary)) ? null : primary;
            if (str != null) {
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(1463397566);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(guestImageButton) | interfaceC3048aMo12172C.mo12268t(str);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cn2.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8417q.m34309G(guestImageButton, str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
                AbstractC72106j.c cVar = new AbstractC72106j.c(str, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(1463410022);
                boolean zMo12203Q2 = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(guestImageButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: cn2.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C8417q.m34310H(interfaceC74590vM234673a, guestImageButton, z14, interfaceC77835d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM241495c, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: cn2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8417q.m34311I(guestImageButton, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m34308F(GuestImageButton guestImageButton, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34307E(guestImageButton, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m34309G(GuestImageButton guestImageButton, String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(clearAndSetSemantics, C85702b.m269157a(guestImageButton.getButton().getAccessibility(), str));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m34310H(InterfaceC74590v interfaceC74590v, GuestImageButton guestImageButton, boolean z14, InterfaceC77835d interfaceC77835d) {
        C8418r.m34346c(interfaceC74590v, guestImageButton.getAnalytics());
        GuestImageButton.Icon icon = guestImageButton.getButton().getIcon();
        String description = icon != null ? icon.getDescription() : null;
        if (description == null) {
            description = "";
        }
        interfaceC77835d.publish(new ProductGalleryOpenSignal(null, new OpenGallerySignalData("Guest photos", new NavigationIconData(description, m34313K(z14))), 1, null));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m34311I(GuestImageButton guestImageButton, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34307E(guestImageButton, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final EnumC54971t m34313K(boolean z14) {
        return z14 ? EnumC54971t.f217475e : EnumC54971t.f217476f;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022b  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34329p(final a00.GuestImages r25, final java.util.List<a00.GuestImages.Item> r26, final int r27, final boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn2.C8417q.m34329p(a00.f, java.util.List, int, boolean, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: q */
    public static final Unit m34330q(GuestImages.Item item, InterfaceC77038w clearAndSetSemantics) {
        GuestImages.Image image;
        Image image2;
        String strM120541e;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "CAROUSEL_IMAGE");
        if (item != null && (image = item.getImage()) != null && (image2 = image.getImage()) != null && (strM120541e = image2.m120541e()) != null) {
            C77035t.m241632d0(clearAndSetSemantics, strM120541e);
        }
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m34331r(InterfaceC74590v interfaceC74590v, GuestImages.Item item, int i14, InterfaceC77835d interfaceC77835d) {
        C8418r.m34345b(interfaceC74590v, item != null ? item.getAnalytics() : null);
        interfaceC77835d.publish(new ProductGalleryOpenImageSignal(null, new OpenSingleImageData(i14, "Guest photos"), 1, null));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m34332s(GuestImages guestImages, List list, int i14, boolean z14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34329p(guestImages, list, i14, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34333t(androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final a00.GuestImages r26, float r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn2.C8417q.m34333t(androidx.compose.ui.Modifier, a00.f, float, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final void m34334u(final GuestImages guestImages, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String text;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(629784651);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(guestImages) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(629784651, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.guestimages.GuestImagesHeading (GuestImages.kt:133)");
            }
            GuestImages.Heading heading = guestImages.getHeading();
            final String str = null;
            if (heading != null && (text = heading.getText()) != null && !StringsKt.m130339n0(text)) {
                str = text;
            }
            if (str != null) {
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12271u(1953882556);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(guestImages) | interfaceC3048aMo12172C.mo12268t(str);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cn2.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8417q.m34335v(guestImages, str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), new EgdsHeading(str, um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cn2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8417q.m34336w(guestImages, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m34335v(GuestImages guestImages, String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, C85702b.m269157a(guestImages.getHeading().getAccessibility(), str));
        C77035t.m241666u0(clearAndSetSemantics, "HEADING");
        C77035t.m241667v(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m34336w(GuestImages guestImages, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34334u(guestImages, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m34337x(Modifier modifier, GuestImages guestImages, float f14, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34333t(modifier, guestImages, f14, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m34338y(Modifier modifier, GuestImages guestImages, float f14, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34333t(modifier, guestImages, f14, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m34339z(Modifier modifier, GuestImages guestImages, float f14, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34333t(modifier, guestImages, f14, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
