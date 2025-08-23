package hw2;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import e60.TripsUIItemCardMediaGalleryImageAction;
import eo0.Event;
import eo0.ImageGalleryOpened;
import ge.EgdsPlainText;
import ge.EgdsStandardBadge;
import ho0.ImageScrollSelected;
import hw2.C33236w;
import hw2.InterfaceC33205b;
import hw2.InterfaceC33207c;
import iu2.C35619p;
import iu2.C35623r;
import k50.TripsUIClickstreamAnalytics;
import ke.Image;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku2.EnumC42182a;
import md0.sa4;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.EnumC76865f;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import x60.ImageGalleryPrimer;
import x60.TripsItemCardGallery;
import x60.TripsItemCardGalleryButton;
import x60.TripsItemCardGallerySheet;
import x60.TripsItemCardMediaGalleryImageCarousel;
import x60.TripsUIUnsaveTrigger;

/* compiled from: TripsUIImageGallery.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aE\u0010\u001b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001av\u0010(\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00172\b\b\u0002\u0010$\u001a\u00020#2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0002\b&H\u0003¢\u0006\u0004\b(\u0010)\u001a9\u00100\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060.2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b0\u00101\u001a)\u00102\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b2\u00103\u001a-\u00105\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060.H\u0003¢\u0006\u0004\b5\u00106\u001a\u0011\u00109\u001a\u000208*\u000207¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010=\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;H\u0000¢\u0006\u0004\b=\u0010>\u001a\u0013\u0010@\u001a\u00020?*\u00020;H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010C\u001a\u00020B*\u00020;H\u0002¢\u0006\u0004\bC\u0010D\"\u001a\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\"\u0018\u0010I\u001a\u00020;*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H\"\u0018\u0010K\u001a\u00020;*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010H\"\u0018\u0010<\u001a\u00020;*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u0018\u0010Q\u001a\u00020N*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006T²\u0006\u000e\u0010S\u001a\u00020R8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroidx/compose/ui/Modifier;", "modifier", "", "isImageOnLeft", "", "R", "(Lke/c2;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lx60/k1;", "carouselData", "G", "(Lx60/k1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lhw2/b;", "media", "M", "(Lhw2/b;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lx60/s0;", "galleryData", "Ltz2/v;", "tracking", "Lhw2/c;", "sheetState", "Lkotlin/Function1;", "updateSheetState", "u", "(Lx60/s0;ZLtz2/v;Lhw2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "s", "(Lx60/k1;Ltz2/v;Lhw2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lx60/t0;", "galleryButton", "Lge/r7;", "standardBadge", "Lx60/y1;", "unSaveTrigger", "Lhw2/a;", "galleryButtonPosition", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "content", "z", "(Lx60/t0;Lge/r7;Lx60/y1;Landroidx/compose/ui/Modifier;Lhw2/c;Lkotlin/jvm/functions/Function1;Lhw2/a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lge/p6;", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function0;", "onClick", "w", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Lge/p6;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "U", "(Lx60/y1;Ltz2/v;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "onClose", "E", "(Lhw2/c;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lmd0/sa4;", "Lku2/a;", "f0", "(Lmd0/sa4;)Lku2/a;", "Lk50/c;", "clickStreamAnalytics", "i0", "(Ltz2/v;Lk50/c;)V", "Leo0/b;", "g0", "(Lk50/c;)Leo0/b;", "Lho0/b;", "h0", "(Lk50/c;)Lho0/b;", "e0", "(Lx60/s0;)Lge/r7;", "c0", "(Lx60/k1;)Lk50/c;", "prevButtonAnalytics", "b0", "nextButtonAnalytics", "a0", "(Lx60/s0;)Lk50/c;", "Lx60/f1;", "d0", "(Lx60/s0;)Lx60/f1;", "sheet", "", "previousPage", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw2.w */
/* loaded from: classes2.dex */
public final class C33236w {

    /* compiled from: TripsUIImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hw2.w$a */
    public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsItemCardMediaGalleryImageCarousel f125222d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f125223e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC33207c, Unit> f125224f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC80867b f125225g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC33207c, Unit> function1, InterfaceC80867b interfaceC80867b) {
            this.f125222d = tripsItemCardMediaGalleryImageCarousel;
            this.f125223e = interfaceC74590v;
            this.f125224f = function1;
            this.f125225g = interfaceC80867b;
        }

        /* renamed from: h */
        public static final Unit m98448h(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel, InterfaceC80867b interfaceC80867b, InterfaceC74590v interfaceC74590v, Function1 function1) {
            TripsItemCardMediaGalleryImageCarousel.Action action = tripsItemCardMediaGalleryImageCarousel.getAction();
            if (action.getTripsUIItemCardMediaGalleryImageAction() != null) {
                TripsUIItemCardMediaGalleryImageAction tripsUIItemCardMediaGalleryImageAction = action.getTripsUIItemCardMediaGalleryImageAction();
                C33236w.m98429i0(interfaceC74590v, tripsUIItemCardMediaGalleryImageAction.getClickstreamAnalytics().getTripsUIClickstreamAnalytics());
                function1.invoke(new InterfaceC33207c.Shown(tripsUIItemCardMediaGalleryImageAction.getSheet().getTripsItemCardGallerySheet()));
            }
            if (action.getTripsUILinkAction() != null) {
                interfaceC80867b.navigate(new InterfaceC80868c.e(action.getTripsUILinkAction().getResource().getUri().getValue(), C80871f.m255876g(action.getTripsUILinkAction().getTarget()), false, false, false, 28, null));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m98449g(InterfaceC2021k ItemCardGalleryImageView, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ItemCardGalleryImageView, "$this$ItemCardGalleryImageView");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1253155493, i14, -1, "com.eg.shareduicomponents.trips.tripItems.gallery.CarouselImageContent.<anonymous> (TripsUIImageGallery.kt:259)");
            }
            TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel = this.f125222d;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1911176820);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f125222d) | interfaceC3048a.mo12203Q(this.f125223e) | interfaceC3048a.mo12268t(this.f125224f) | interfaceC3048a.mo12203Q(this.f125225g);
            final TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel2 = this.f125222d;
            final InterfaceC80867b interfaceC80867b = this.f125225g;
            final InterfaceC74590v interfaceC74590v = this.f125223e;
            final Function1<InterfaceC33207c, Unit> function1 = this.f125224f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hw2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33236w.a.m98448h(tripsItemCardMediaGalleryImageCarousel2, interfaceC80867b, interfaceC74590v, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C33236w.m98392G(tripsItemCardMediaGalleryImageCarousel, C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), "gallery-media-carousel-tag"), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m98449g(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hw2.w$b */
    public static final class b implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsItemCardGallery f125226d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f125227e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC33207c, Unit> f125228f;

        /* renamed from: g */
        public final /* synthetic */ boolean f125229g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TripsItemCardGallery tripsItemCardGallery, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC33207c, Unit> function1, boolean z14) {
            this.f125226d = tripsItemCardGallery;
            this.f125227e = interfaceC74590v;
            this.f125228f = function1;
            this.f125229g = z14;
        }

        /* renamed from: h */
        public static final Unit m98451h(TripsItemCardGallery tripsItemCardGallery, InterfaceC74590v interfaceC74590v, Function1 function1) {
            C33236w.m98429i0(interfaceC74590v, C33236w.m98413a0(tripsItemCardGallery));
            function1.invoke(new InterfaceC33207c.Shown(C33236w.m98419d0(tripsItemCardGallery)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m98452g(InterfaceC2021k ItemCardGalleryImageView, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(ItemCardGalleryImageView, "$this$ItemCardGalleryImageView");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1598150104, i14, -1, "com.eg.shareduicomponents.trips.tripItems.gallery.GalleryImageContent.<anonymous> (TripsUIImageGallery.kt:225)");
            }
            Image image = this.f125226d.getImage().getImage();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1840638646);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f125226d) | interfaceC3048a.mo12203Q(this.f125227e) | interfaceC3048a.mo12268t(this.f125228f);
            final TripsItemCardGallery tripsItemCardGallery = this.f125226d;
            final InterfaceC74590v interfaceC74590v = this.f125227e;
            final Function1<InterfaceC33207c, Unit> function1 = this.f125228f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hw2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33236w.b.m98451h(tripsItemCardGallery, interfaceC74590v, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C33236w.m98403R(image, C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), "gallery-media-image-tag"), this.f125229g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m98452g(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hw2.w$c */
    public static final class c implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsItemCardMediaGalleryImageCarousel f125230d;

        public c(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel) {
            this.f125230d = tripsItemCardMediaGalleryImageCarousel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m98454h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m98455g(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1682468984, i16, -1, "com.eg.shareduicomponents.trips.tripItems.gallery.TripsUIItemCardCarousel.<anonymous> (TripsUIImageGallery.kt:154)");
            }
            TripsItemCardMediaGalleryImageCarousel.Item item = this.f125230d.m258667f().get(i14);
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(item.getImage().m120543g(), true, null, false, 12, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            String strM120541e = item.getImage().m120541e();
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(319048586);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hw2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33236w.c.m98454h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(remote, C3519q2.m15206a(C77028m.m241498f(modifierM7571f, false, (Function1) objMo12199O, 1, null), "gallery-media-image-tag"), strM120541e, null, enumC62199a, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m98455g(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hw2.w$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f125231a;

        static {
            int[] iArr = new int[sa4.values().length];
            try {
                iArr[sa4.f199697g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sa4.f199698h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f125231a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m98386A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m98387B(InterfaceC74590v interfaceC74590v, TripsItemCardGalleryButton tripsItemCardGalleryButton, Function1 function1) {
        m98429i0(interfaceC74590v, tripsItemCardGalleryButton.getClickstreamAnalytics().getTripsUIClickstreamAnalytics());
        function1.invoke(new InterfaceC33207c.Shown(tripsItemCardGalleryButton.getSheet().getTripsItemCardGallerySheet()));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m98388C(Function1 function1) {
        function1.invoke(InterfaceC33207c.a.f125124a);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m98389D(TripsItemCardGalleryButton tripsItemCardGalleryButton, EgdsStandardBadge egdsStandardBadge, TripsUIUnsaveTrigger tripsUIUnsaveTrigger, Modifier modifier, InterfaceC33207c interfaceC33207c, Function1 function1, EnumC33203a enumC33203a, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m98446z(tripsItemCardGalleryButton, egdsStandardBadge, tripsUIUnsaveTrigger, modifier, interfaceC33207c, function1, enumC33203a, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m98390E(final InterfaceC33207c interfaceC33207c, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1597613365);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC33207c) : interfaceC3048aMo12172C.mo12203Q(interfaceC33207c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1597613365, i15, -1, "com.eg.shareduicomponents.trips.tripItems.gallery.ShowImageGallery (TripsUIImageGallery.kt:416)");
            }
            if (Intrinsics.m123810e(interfaceC33207c, InterfaceC33207c.a.f125124a)) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                if (!(interfaceC33207c instanceof InterfaceC33207c.Shown)) {
                    throw new NoWhenBranchMatchedException();
                }
                TripsItemCardGallerySheet sheet = ((InterfaceC33207c.Shown) interfaceC33207c).getSheet();
                ImageGalleryPrimer imageGalleryPrimer = sheet.getPrimer().getImageGalleryPrimer();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C35623r.m106369b(null, imageGalleryPrimer.getTripId(), imageGalleryPrimer.getItemId(), EnumC81214a.f335355e, EnumC76865f.f311914f, null, false, null, null, null, C35619p.m106355f(sheet.getGalleryToolbar().getImageGallerySheetToolbar(), interfaceC74590v, function0, interfaceC3048aMo12172C, i15 & 1008), m98423f0(sheet.getInitialLayout()), interfaceC3048a2, 27648, 0, 993);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hw2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33236w.m98391F(interfaceC33207c, interfaceC74590v, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m98391F(InterfaceC33207c interfaceC33207c, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98390E(interfaceC33207c, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98392G(final x60.TripsItemCardMediaGalleryImageCarousel r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33236w.m98392G(x60.k1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m98393H(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, int i14) {
        if (i14 < m98396K(interfaceC53449i1)) {
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM98417c0 = m98417c0(tripsItemCardMediaGalleryImageCarousel);
            interfaceC74590v.track(m98427h0(tripsUIClickstreamAnalyticsM98417c0), tripsUIClickstreamAnalyticsM98417c0.getPayload());
        } else {
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM98415b0 = m98415b0(tripsItemCardMediaGalleryImageCarousel);
            interfaceC74590v.track(m98427h0(tripsUIClickstreamAnalyticsM98415b0), tripsUIClickstreamAnalyticsM98415b0.getPayload());
        }
        m98397L(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m98394I(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98392G(tripsItemCardMediaGalleryImageCarousel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final int m98395J(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel) {
        return tripsItemCardMediaGalleryImageCarousel.m258667f().size();
    }

    /* renamed from: K */
    public static final int m98396K(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: L */
    public static final void m98397L(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: M */
    public static final void m98398M(@NotNull final InterfaceC33205b media, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifier2;
        final boolean z16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(media, "media");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2029301582);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(media) : interfaceC3048aMo12172C.mo12203Q(media) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            z16 = z14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier4 = modifier;
            boolean z17 = true;
            if (i18 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2029301582, i16, -1, "com.eg.shareduicomponents.trips.tripItems.gallery.TripsUIItemCardGalleryImage (TripsUIImageGallery.kt:177)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1370863331);
            if ((i16 & 14) != 4 && ((i16 & 8) == 0 || !interfaceC3048aMo12172C.mo12268t(media))) {
                z17 = false;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(InterfaceC33207c.a.f125124a, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1370867506);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: hw2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33236w.m98401P(interfaceC53449i1, (InterfaceC33207c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (media instanceof InterfaceC33205b.CardGallery) {
                interfaceC3048aMo12172C.mo12271u(-452682746);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                modifier2 = modifier4;
                boolean z18 = z14;
                m98441u(((InterfaceC33205b.CardGallery) media).getGallery(), z18, tracking, m98399N(interfaceC53449i1), function1, modifier2, interfaceC3048a2, ((i16 >> 3) & 112) | ((i16 << 12) & 458752), 0);
                z15 = z18;
                interfaceC3048a2.mo12262r();
            } else {
                z15 = z14;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                modifier2 = modifier4;
                if (media instanceof InterfaceC33205b.CardGalleryImageCarousel) {
                    interfaceC3048a2.mo12271u(-452306158);
                    m98439s(((InterfaceC33205b.CardGalleryImageCarousel) media).getCarousel(), tracking, m98399N(interfaceC53449i1), function1, modifier2, interfaceC3048a2, (i16 << 9) & 57344, 0);
                    interfaceC3048a2 = interfaceC3048a2;
                    modifier2 = modifier2;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(1370891843);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z16 = z15;
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hw2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33236w.m98402Q(media, modifier3, z16, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final InterfaceC33207c m98399N(InterfaceC53449i1<InterfaceC33207c> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: O */
    public static final void m98400O(InterfaceC53449i1<InterfaceC33207c> interfaceC53449i1, InterfaceC33207c interfaceC33207c) {
        interfaceC53449i1.setValue(interfaceC33207c);
    }

    /* renamed from: P */
    public static final Unit m98401P(InterfaceC53449i1 interfaceC53449i1, InterfaceC33207c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m98400O(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m98402Q(InterfaceC33205b interfaceC33205b, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98398M(interfaceC33205b, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98403R(@org.jetbrains.annotations.NotNull final ke.Image r23, androidx.compose.p019ui.Modifier r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33236w.m98403R(ke.c2, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S */
    public static final Unit m98404S(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m98405T(Image image, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98403R(image, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98406U(final x60.TripsUIUnsaveTrigger r17, final tz2.InterfaceC74590v r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33236w.m98406U(x60.y1, tz2.v, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m98407V(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m98408W(TripsUIUnsaveTrigger tripsUIUnsaveTrigger, InterfaceC74590v interfaceC74590v, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98406U(tripsUIUnsaveTrigger, interfaceC74590v, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final TripsUIClickstreamAnalytics m98413a0(TripsItemCardGallery tripsItemCardGallery) {
        return tripsItemCardGallery.getAction().getTripsUIItemCardMediaGalleryImageAction().getClickstreamAnalytics().getTripsUIClickstreamAnalytics();
    }

    /* renamed from: b0 */
    public static final TripsUIClickstreamAnalytics m98415b0(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel) {
        return tripsItemCardMediaGalleryImageCarousel.getCarousel().getTripsUICarousel().getNextButton().getAnalytics().getTripsUIClickstreamAnalytics();
    }

    /* renamed from: c0 */
    public static final TripsUIClickstreamAnalytics m98417c0(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel) {
        return tripsItemCardMediaGalleryImageCarousel.getCarousel().getTripsUICarousel().getPrevButton().getAnalytics().getTripsUIClickstreamAnalytics();
    }

    /* renamed from: d0 */
    public static final TripsItemCardGallerySheet m98419d0(TripsItemCardGallery tripsItemCardGallery) {
        return tripsItemCardGallery.getAction().getTripsUIItemCardMediaGalleryImageAction().getSheet().getTripsItemCardGallerySheet();
    }

    /* renamed from: e0 */
    public static final EgdsStandardBadge m98421e0(TripsItemCardGallery tripsItemCardGallery) {
        TripsItemCardGallery.Badge badge = tripsItemCardGallery.getBadge();
        if (badge != null) {
            return badge.getEgdsStandardBadge();
        }
        return null;
    }

    @NotNull
    /* renamed from: f0 */
    public static final EnumC42182a m98423f0(@NotNull sa4 sa4Var) {
        Intrinsics.checkNotNullParameter(sa4Var, "<this>");
        int i14 = d.f125231a[sa4Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC42182a.f167301e : EnumC42182a.f167301e : EnumC42182a.f167302f;
    }

    /* renamed from: g0 */
    public static final ImageGalleryOpened m98425g0(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ImageGalleryOpened(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: h0 */
    public static final ImageScrollSelected m98427h0(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ImageScrollSelected(new ho0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: i0 */
    public static final void m98429i0(@NotNull InterfaceC74590v tracking, @NotNull TripsUIClickstreamAnalytics clickStreamAnalytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(clickStreamAnalytics, "clickStreamAnalytics");
        tracking.track(m98425g0(clickStreamAnalytics), clickStreamAnalytics.getPayload());
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98439s(final x60.TripsItemCardMediaGalleryImageCarousel r17, final tz2.InterfaceC74590v r18, final hw2.InterfaceC33207c r19, final kotlin.jvm.functions.Function1<? super hw2.InterfaceC33207c, kotlin.Unit> r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33236w.m98439s(x60.k1, tz2.v, hw2.c, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m98440t(TripsItemCardMediaGalleryImageCarousel tripsItemCardMediaGalleryImageCarousel, InterfaceC74590v interfaceC74590v, InterfaceC33207c interfaceC33207c, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m98439s(tripsItemCardMediaGalleryImageCarousel, interfaceC74590v, interfaceC33207c, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98441u(final x60.TripsItemCardGallery r16, final boolean r17, final tz2.InterfaceC74590v r18, final hw2.InterfaceC33207c r19, final kotlin.jvm.functions.Function1<? super hw2.InterfaceC33207c, kotlin.Unit> r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33236w.m98441u(x60.s0, boolean, tz2.v, hw2.c, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m98442v(TripsItemCardGallery tripsItemCardGallery, boolean z14, InterfaceC74590v interfaceC74590v, InterfaceC33207c interfaceC33207c, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m98441u(tripsItemCardGallery, z14, interfaceC74590v, interfaceC33207c, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98443w(com.bex.graphqlmodels.egds.fragment.Icon r21, final ge.EgdsPlainText r22, final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33236w.m98443w(com.bex.graphqlmodels.egds.fragment.Icon, ge.p6, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m98444x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m98445y(Icon icon, EgdsPlainText egdsPlainText, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m98443w(icon, egdsPlainText, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98446z(final x60.TripsItemCardGalleryButton r32, final ge.EgdsStandardBadge r33, final x60.TripsUIUnsaveTrigger r34, androidx.compose.p019ui.Modifier r35, final hw2.InterfaceC33207c r36, final kotlin.jvm.functions.Function1<? super hw2.InterfaceC33207c, kotlin.Unit> r37, hw2.EnumC33203a r38, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33236w.m98446z(x60.t0, ge.r7, x60.y1, androidx.compose.ui.Modifier, hw2.c, kotlin.jvm.functions.Function1, hw2.a, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }
}
