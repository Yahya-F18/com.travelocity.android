package vc2;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ec2.AbstractC24579a;
import ik3.PagerState;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kq1.C41550c;
import md0.vr0;
import mq1.C53028m;
import nq1.C55864c;
import nq1.ImageCarouselData;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p469o9.C57178i;
import qc3.EnumC62201c;
import qr1.C62959d;
import s72.C68042r;
import ta2.C72049a;
import tc2.C72095a;
import tc2.C72096b;
import tz2.InterfaceC74590v;
import va2.C77517d;
import vc2.C77637m;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyGallery.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001aè\u0001\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000628\b\u0002\u0010\u0018\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u00122M\b\u0002\u0010\u001e\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00170\u0019H\u0001¢\u0006\u0004\b\u001f\u0010 \u001aS\u0010&\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u00012\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170%H\u0003¢\u0006\u0004\b&\u0010'¨\u0006*²\u0006\u000e\u0010(\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lnq1/b;", "w", "()Ljava/util/List;", "Landroidx/compose/ui/Modifier;", "modifier", "", "isCompactCardView", "Lvc2/c;", "data", "", "cardIndex", "startIndex", "Landroidx/compose/foundation/layout/f1;", "pagerPadding", "Lqc3/c;", "imageContentMode", "isInRoomCard", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "galleryIconClicked", "", "onGalleryAction", "Lkotlin/Function3;", "currentImageIndex", "previousImageIndex", "Lec2/a;", "swipeDirection", "onImageSwipe", "k", "(Landroidx/compose/ui/Modifier;ZLvc2/c;IILandroidx/compose/foundation/layout/f1;Lqc3/c;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "item", "nextItem", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "h", "(ZLnq1/b;Lnq1/b;Ltz2/v;Lqc3/c;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "currentIndex", "previousIndex", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vc2.m */
/* loaded from: classes19.dex */
public final class C77637m {

    /* compiled from: PropertyGallery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.gallery.propertygallery.PropertyGalleryKt$ItemContent$1$1", m123675f = "PropertyGallery.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: vc2.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316668d;

        /* renamed from: e */
        public final /* synthetic */ ImageCarouselData f316669e;

        /* renamed from: f */
        public final /* synthetic */ Context f316670f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC29139e f316671g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ImageCarouselData imageCarouselData, Context context, InterfaceC29139e interfaceC29139e, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f316669e = imageCarouselData;
            this.f316670f = context;
            this.f316671g = interfaceC29139e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f316669e, this.f316670f, this.f316671g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String url;
            C23268a.m68194g();
            if (this.f316668d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ImageCarouselData imageCarouselData = this.f316669e;
            if (imageCarouselData != null && (url = imageCarouselData.getUrl()) != null) {
                Context context = this.f316670f;
                InterfaceC29139e interfaceC29139e = this.f316671g;
                C57178i c57178iM178252a = new C57178i.a(context).m178255d(url).m178252a();
                if (interfaceC29139e == null || interfaceC29139e.mo86755b(c57178iM178252a) == null) {
                    C29135a.m86713a(context).mo86755b(c57178iM178252a);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vc2.m$b */
    public static final class b implements Function5<ImageCarouselData, ImageCarouselData, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f316672d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f316673e;

        /* renamed from: f */
        public final /* synthetic */ EnumC62201c f316674f;

        /* renamed from: g */
        public final /* synthetic */ boolean f316675g;

        /* renamed from: h */
        public final /* synthetic */ Function2<Integer, Boolean, Unit> f316676h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(boolean z14, InterfaceC74590v interfaceC74590v, EnumC62201c enumC62201c, boolean z15, Function2<? super Integer, ? super Boolean, Unit> function2) {
            this.f316672d = z14;
            this.f316673e = interfaceC74590v;
            this.f316674f = enumC62201c;
            this.f316675g = z15;
            this.f316676h = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m243557h(Function2 function2, int i14) {
            function2.invoke(Integer.valueOf(i14), Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m243558g(ImageCarouselData item, ImageCarouselData imageCarouselData, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1708763263, i15, -1, "com.eg.shareduicomponents.lodging.gallery.propertygallery.PropertyGalleryCarousel.<anonymous> (PropertyGallery.kt:130)");
            }
            boolean z14 = this.f316672d;
            InterfaceC74590v interfaceC74590v = this.f316673e;
            EnumC62201c enumC62201c = this.f316674f;
            boolean z15 = this.f316675g;
            interfaceC3048a.mo12271u(1754813690);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f316676h) | ((((i15 & 896) ^ 384) > 256 && interfaceC3048a.mo12283y(i14)) || (i15 & 384) == 256);
            final Function2<Integer, Boolean, Unit> function2 = this.f316676h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vc2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77637m.b.m243557h(function2, i14);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C77637m.m243540h(z14, item, imageCarouselData, interfaceC74590v, enumC62201c, z15, (Function0) objMo12199O, interfaceC3048a, (i15 << 3) & 1008, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(ImageCarouselData imageCarouselData, ImageCarouselData imageCarouselData2, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m243558g(imageCarouselData, imageCarouselData2, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vc2.m$c */
    public static final class c implements Function6<InterfaceC2021k, Integer, Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ImageCarouselData> f316677d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f316678e;

        /* renamed from: f */
        public final /* synthetic */ PropertyGalleryData f316679f;

        /* renamed from: g */
        public final /* synthetic */ boolean f316680g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f316681h;

        /* renamed from: i */
        public final /* synthetic */ Function2<Integer, Boolean, Unit> f316682i;

        /* renamed from: j */
        public final /* synthetic */ PagerState f316683j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53434f1 f316684k;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<ImageCarouselData> list, InterfaceC2006f1 interfaceC2006f1, PropertyGalleryData propertyGalleryData, boolean z14, InterfaceC74590v interfaceC74590v, Function2<? super Integer, ? super Boolean, Unit> function2, PagerState pagerState, InterfaceC53434f1 interfaceC53434f1) {
            this.f316677d = list;
            this.f316678e = interfaceC2006f1;
            this.f316679f = propertyGalleryData;
            this.f316680g = z14;
            this.f316681h = interfaceC74590v;
            this.f316682i = function2;
            this.f316683j = pagerState;
            this.f316684k = interfaceC53434f1;
        }

        /* renamed from: h */
        public static final Unit m243560h(boolean z14, InterfaceC74590v interfaceC74590v, Function2 function2, PagerState pagerState) {
            C72096b c72096bM224962m = z14 ? C72095a.f289039a.m224962m() : C72095a.f289039a.m224953d();
            InterfaceC74590v.a.m234672f(interfaceC74590v, c72096bM224962m.getEventName(), c72096bM224962m.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), null, null, 12, null);
            function2.invoke(Integer.valueOf(pagerState.m104309f()), Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m243561g(InterfaceC2021k EgdsCarouselWithCustomOverlay, int i14, int i15, Integer num, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
            int i17;
            Integer num2;
            GalleryTriggerData dialogTriggerData;
            Intrinsics.checkNotNullParameter(EgdsCarouselWithCustomOverlay, "$this$EgdsCarouselWithCustomOverlay");
            if ((i16 & 48) == 0) {
                i17 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i16;
            } else {
                i17 = i16;
            }
            if ((i16 & 384) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 256 : 128;
            }
            if ((i16 & 3072) == 0) {
                num2 = num;
                i17 |= interfaceC3048a.mo12268t(num2) ? 2048 : 1024;
            } else {
                num2 = num;
            }
            if ((i17 & 9361) == 9360 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1913790278, i17, -1, "com.eg.shareduicomponents.lodging.gallery.propertygallery.PropertyGalleryCarousel.<anonymous> (PropertyGallery.kt:142)");
            }
            C77637m.m243551s(this.f316684k, i14);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            BoxKt.m7200a(C77517d.m243247d(C2043r1.m7574i(modifierM7573h, c18518c.m48508y4(interfaceC3048a, i18)), C72049a.m224845b(AbstractC3154b0.INSTANCE, C77517d.m243245b(interfaceC3048a, 0)), 0.0f, 0, 6, null), interfaceC3048a, 0);
            if (this.f316677d.size() > 1) {
                Modifier modifierM7573h2 = C2043r1.m7573h(C1998d1.m7347j(companion, this.f316678e), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h2);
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
                C53028m.m166539m(i14, num2, i15, null, 0, 0L, 0L, interfaceC3048a, ((i17 >> 3) & 14) | ((i17 >> 6) & 112) | (i17 & 896), Constants.SWIPE_MIN_DISTANCE);
                interfaceC3048a.mo12244l();
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i18), c18518c.m48112A5(interfaceC3048a, i18), 3, null);
                Integer numValueOf = Integer.valueOf(this.f316677d.size());
                PropertyGalleryData propertyGalleryData = this.f316679f;
                C62959d iconData = (propertyGalleryData == null || (dialogTriggerData = propertyGalleryData.getDialogTriggerData()) == null) ? null : dialogTriggerData.getIconData();
                interfaceC3048a.mo12271u(1754851650);
                boolean zMo12274v = interfaceC3048a.mo12274v(this.f316680g) | interfaceC3048a.mo12203Q(this.f316681h) | interfaceC3048a.mo12268t(this.f316682i) | interfaceC3048a.mo12268t(this.f316683j);
                final boolean z14 = this.f316680g;
                final InterfaceC74590v interfaceC74590v = this.f316681h;
                final Function2<Integer, Boolean, Unit> function2 = this.f316682i;
                final PagerState pagerState = this.f316683j;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: vc2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77637m.c.m243560h(z14, interfaceC74590v, function2, pagerState);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C41550c.m130925c(modifierM7352o, numValueOf, iconData, (Function0) objMo12199O, interfaceC3048a, C62959d.f251130g << 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(InterfaceC2021k interfaceC2021k, Integer num, Integer num2, Integer num3, InterfaceC3048a interfaceC3048a, Integer num4) throws Resources.NotFoundException {
            m243561g(interfaceC2021k, num.intValue(), num2.intValue(), num3, interfaceC3048a, num4.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0135  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243540h(final boolean r26, final nq1.ImageCarouselData r27, final nq1.ImageCarouselData r28, final tz2.InterfaceC74590v r29, qc3.EnumC62201c r30, boolean r31, final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vc2.C77637m.m243540h(boolean, nq1.b, nq1.b, tz2.v, qc3.c, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m243541i(ImageCarouselData imageCarouselData, boolean z14, InterfaceC74590v interfaceC74590v, Function0 function0) {
        if (imageCarouselData.getImageClickAction() == null || !z14) {
            C72096b c72096bM224954e = C72095a.f289039a.m224954e();
            InterfaceC74590v.a.m234672f(interfaceC74590v, c72096bM224954e.getEventName(), c72096bM224954e.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), null, null, 12, null);
        } else {
            vr0 eventType = imageCarouselData.getImageClickAction().getAnalytics().getEventType();
            if (eventType != null && eventType.name() != null) {
                vr0 eventType2 = imageCarouselData.getImageClickAction().getAnalytics().getEventType();
                C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(imageCarouselData.getImageClickAction().getAnalytics().getLinkName(), imageCarouselData.getImageClickAction().getAnalytics().getReferrerId(), eventType2));
            }
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m243542j(boolean z14, ImageCarouselData imageCarouselData, ImageCarouselData imageCarouselData2, InterfaceC74590v interfaceC74590v, EnumC62201c enumC62201c, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243540h(z14, imageCarouselData, imageCarouselData2, interfaceC74590v, enumC62201c, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243543k(androidx.compose.p019ui.Modifier r33, boolean r34, final vc2.PropertyGalleryData r35, int r36, int r37, androidx.compose.foundation.layout.InterfaceC2006f1 r38, qc3.EnumC62201c r39, boolean r40, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> r41, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super ec2.AbstractC24579a, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vc2.C77637m.m243543k(androidx.compose.ui.Modifier, boolean, vc2.c, int, int, androidx.compose.foundation.layout.f1, qc3.c, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m243544l(int i14, boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m243545m(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: n */
    public static final Unit m243546n(PropertyGalleryData propertyGalleryData, boolean z14, int i14, Function3 function3, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC74590v interfaceC74590v, int i15) {
        C72096b c72096bM224963n;
        AbstractC24579a aVar;
        if (m243550r(interfaceC53434f1) != i15) {
            m243545m(interfaceC53434f12, m243550r(interfaceC53434f1));
            m243551s(interfaceC53434f1, i15);
            if (m243552t(interfaceC53434f12) != -1 && propertyGalleryData != null) {
                if (i15 > m243552t(interfaceC53434f12)) {
                    c72096bM224963n = z14 ? C72095a.f289039a.m224964o(m243552t(interfaceC53434f12)) : propertyGalleryData.getNavAnalytics() != null ? C72095a.f289039a.m224959j(propertyGalleryData.getNavAnalytics(), propertyGalleryData.getPropertyId(), i14, i15) : null;
                    aVar = new AbstractC24579a.b(null, null, 3, null);
                } else {
                    c72096bM224963n = z14 ? C72095a.f289039a.m224963n(m243552t(interfaceC53434f12)) : propertyGalleryData.getNavAnalytics() != null ? C72095a.f289039a.m224958i(propertyGalleryData.getNavAnalytics(), propertyGalleryData.getPropertyId(), i14, i15) : null;
                    aVar = new AbstractC24579a.a(null, null, 3, null);
                }
                if (c72096bM224963n != null) {
                    InterfaceC74590v.a.m234672f(interfaceC74590v, c72096bM224963n.getEventName(), c72096bM224963n.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), null, null, 12, null);
                }
                if (i15 != m243552t(interfaceC53434f12)) {
                    function3.invoke(Integer.valueOf(i15), Integer.valueOf(m243552t(interfaceC53434f12)), aVar);
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m243547o(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m243548p(Modifier modifier, boolean z14, PropertyGalleryData propertyGalleryData, int i14, int i15, InterfaceC2006f1 interfaceC2006f1, EnumC62201c enumC62201c, boolean z15, Function2 function2, Function3 function3, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m243543k(modifier, z14, propertyGalleryData, i14, i15, interfaceC2006f1, enumC62201c, z15, function2, function3, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m243549q(int i14, int i15, AbstractC24579a abstractC24579a) {
        Intrinsics.checkNotNullParameter(abstractC24579a, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final int m243550r(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: s */
    public static final void m243551s(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: t */
    public static final int m243552t(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    @NotNull
    /* renamed from: w */
    public static final List<ImageCarouselData> m243555w() {
        String string = Uri.parse(String.valueOf(C18515R.drawable.image__missing__fill)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return C41062e.m123518e(C55864c.m174314c(string));
    }
}
