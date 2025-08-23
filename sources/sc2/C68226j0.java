package sc2;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.lodging.C9324R;
import ik3.PagerState;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.List;
import jq1.C37809j;
import jq1.EnumC37810k;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54975x;
import nq1.AbstractC55875h0;
import nq1.CarouselImageTrackingData;
import nq1.ImageCarouselData;
import of2.AbstractC57466a;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import sc2.C68226j0;
import sy.C70663lj;
import tc2.C72095a;
import tc2.C72096b;
import tz2.InterfaceC74590v;
import vc2.PropertyGalleryAnalyticsData;

/* compiled from: PropertyGalleryFullScreen.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÌ\u0001\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010 \u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a3\u0010#\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00162\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0003¢\u0006\u0004\b#\u0010$\u001ap\u0010+\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\t2#\b\u0002\u0010*\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00140\u0010H\u0003¢\u0006\u0004\b+\u0010,\u001a9\u0010-\u001a\u00020\u00142\b\b\u0002\u0010\r\u001a\u00020\u000b2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b-\u0010.\u001au\u00103\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u00100\u001a\u0004\u0018\u00010\t2\b\u00102\u001a\u0004\u0018\u0001012\b\b\u0002\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u0010H\u0000¢\u0006\u0004\b3\u00104\u001a\u001f\u00106\u001a\u00020\u00022\u0006\u00105\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0001¢\u0006\u0004\b6\u00107\u001aO\u0010>\u001a\u00020=2\u0006\u0010&\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u00100\u001a\u0004\u0018\u00010\t2\b\u00108\u001a\u0004\u0018\u00010\u00052\u0006\u00109\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010\u00022\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?\u001a-\u0010A\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\bA\u0010B\u001a)\u0010F\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\b\u0010E\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\bF\u0010G\u001a\u001b\u0010K\u001a\u00020\u0014*\u00020H2\u0006\u0010J\u001a\u00020IH\u0000¢\u0006\u0004\bK\u0010L¨\u0006P²\u0006\u000e\u0010'\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010N\u001a\u00020M8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010O\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "", "Lnq1/a;", "carouselImageTrackingData", "Lnq1/b;", "images", "", "startIndex", "", "isPinchToZoomEnabled", "isRoomsAndRates", "roomTypeCode", "ratePlanCode", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "imageIndex", "", "onNavigationClick", "Lnd3/x;", "toolbarType", "Lsy/lj;", "reserveButtonData", "Lof2/a;", "actionHandler", "z", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IZZLjava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lnd3/x;Lsy/lj;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lkotlin/Function0;", "content", "r", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "type", "t", "(Landroidx/compose/ui/Modifier;Lnd3/x;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "item", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "isOnScreenElementsVisible", "pageCount", "Lnq1/h0;", "interaction", "w", "(Landroidx/compose/ui/Modifier;Lnq1/b;IZZZILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "n", "(ZLkotlin/jvm/functions/Function1;Lsy/lj;Landroidx/compose/runtime/a;II)V", "isSwipeRight", "imageListSize", "Lke/l;", "analytics", "b0", "(ZILjava/lang/String;Ljava/lang/Integer;Lke/l;ZIILnq1/a;Lkotlin/jvm/functions/Function1;)V", "currentIndex", "Z", "(IILandroidx/compose/runtime/a;I)Ljava/lang/String;", "carouselImageAnalyticsData", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Lvc2/b$a;", "interactionType", "Lvc2/b;", "Y", "(ILjava/lang/String;Ljava/lang/Integer;Lnq1/a;Ljava/lang/String;Ljava/lang/String;Lvc2/b$a;)Lvc2/b;", "extraAnalyticsData", "W", "(Ljava/lang/String;Ljava/lang/String;II)Ljava/lang/String;", "currentItem", "totalItems", "itemDescription", "X", "(IILjava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "Ltz2/v;", "Ltc2/b;", "event", "a0", "(Ltz2/v;Ltc2/b;)V", "Ljq1/k;", "imageSwipe", "previousIndex", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sc2.j0 */
/* loaded from: classes19.dex */
public final class C68226j0 {

    /* compiled from: PropertyGalleryFullScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sc2.j0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC54975x f272967d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f272968e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f272969f;

        /* renamed from: g */
        public final /* synthetic */ String f272970g;

        /* renamed from: h */
        public final /* synthetic */ List<ImageCarouselData> f272971h;

        /* renamed from: i */
        public final /* synthetic */ int f272972i;

        /* renamed from: j */
        public final /* synthetic */ PagerState f272973j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Integer, Unit> f272974k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<EnumC37810k> f272975l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f272976m;

        /* renamed from: n */
        public final /* synthetic */ boolean f272977n;

        /* renamed from: o */
        public final /* synthetic */ boolean f272978o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC74590v f272979p;

        /* renamed from: q */
        public final /* synthetic */ Function1<AbstractC57466a, Unit> f272980q;

        /* compiled from: PropertyGalleryFullScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sc2.j0$a$a, reason: collision with other inner class name */
        public static final class C90124a implements Function5<ImageCarouselData, ImageCarouselData, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<ImageCarouselData> f272981d;

            /* renamed from: e */
            public final /* synthetic */ boolean f272982e;

            /* renamed from: f */
            public final /* synthetic */ boolean f272983f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74590v f272984g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f272985h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<EnumC37810k> f272986i;

            public C90124a(List<ImageCarouselData> list, boolean z14, boolean z15, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<EnumC37810k> interfaceC53449i12) {
                this.f272981d = list;
                this.f272982e = z14;
                this.f272983f = z15;
                this.f272984g = interfaceC74590v;
                this.f272985h = interfaceC53449i1;
                this.f272986i = interfaceC53449i12;
            }

            /* renamed from: h */
            public static final Unit m214079h(boolean z14, InterfaceC74590v interfaceC74590v, int i14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC55875h0 interaction) {
                EnumC37810k enumC37810k;
                Intrinsics.checkNotNullParameter(interaction, "interaction");
                if (interaction instanceof AbstractC55875h0.b) {
                    if (((AbstractC55875h0.b) interaction).getIsSwipeLeft()) {
                        EnumC37810k enumC37810kM214027M = C68226j0.m214027M(interfaceC53449i1);
                        enumC37810k = EnumC37810k.f145259d;
                        if (enumC37810kM214027M == enumC37810k) {
                            enumC37810k = EnumC37810k.f145261f;
                        }
                    } else {
                        EnumC37810k enumC37810kM214027M2 = C68226j0.m214027M(interfaceC53449i1);
                        enumC37810k = EnumC37810k.f145260e;
                        if (enumC37810kM214027M2 == enumC37810k) {
                            enumC37810k = EnumC37810k.f145262g;
                        }
                    }
                    C68226j0.m214016B(interfaceC53449i1, enumC37810k);
                } else {
                    if (!(interaction instanceof AbstractC55875h0.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (z14) {
                        C68226j0.m214042a0(interfaceC74590v, C72095a.f289039a.m224961l(i14));
                    } else {
                        C68226j0.m214042a0(interfaceC74590v, C72095a.f289039a.m224960k(i14));
                    }
                    C68226j0.m214026L(interfaceC53449i12, !((AbstractC55875h0.a) interaction).getIsZoomedIn());
                }
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m214080g(ImageCarouselData item, ImageCarouselData imageCarouselData, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1371987221, i15, -1, "com.eg.shareduicomponents.lodging.gallery.PropertyGalleryFullScreenView.<anonymous>.<anonymous> (PropertyGalleryFullScreen.kt:154)");
                }
                boolean zM214025K = C68226j0.m214025K(this.f272985h);
                int size = this.f272981d.size();
                boolean z14 = this.f272982e;
                boolean z15 = this.f272983f;
                interfaceC3048a.mo12271u(-2120570938);
                int i16 = i15 & 896;
                boolean zMo12274v = interfaceC3048a.mo12274v(this.f272983f) | interfaceC3048a.mo12203Q(this.f272984g) | (((i16 ^ 384) > 256 && interfaceC3048a.mo12283y(i14)) || (i15 & 384) == 256);
                final boolean z16 = this.f272983f;
                final InterfaceC74590v interfaceC74590v = this.f272984g;
                final InterfaceC53449i1<EnumC37810k> interfaceC53449i1 = this.f272986i;
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f272985h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function1 function1 = new Function1() { // from class: sc2.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68226j0.a.C90124a.m214079h(z16, interfaceC74590v, i14, interfaceC53449i1, interfaceC53449i12, (AbstractC55875h0) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(function1);
                    objMo12199O = function1;
                }
                interfaceC3048a.mo12262r();
                C68226j0.m214065w(null, item, i14, zM214025K, z14, z15, size, (Function1) objMo12199O, interfaceC3048a, i16 | ((i15 << 3) & 112), 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(ImageCarouselData imageCarouselData, ImageCarouselData imageCarouselData2, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m214080g(imageCarouselData, imageCarouselData2, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: PropertyGalleryFullScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sc2.j0$a$b */
        public static final class b implements Function6<InterfaceC2021k, Integer, Integer, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<AbstractC57466a, Unit> f272987d;

            /* renamed from: e */
            public final /* synthetic */ boolean f272988e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53434f1 f272989f;

            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super AbstractC57466a, Unit> function1, boolean z14, C70663lj c70663lj, InterfaceC53434f1 interfaceC53434f1) {
                this.f272987d = function1;
                this.f272988e = z14;
                this.f272989f = interfaceC53434f1;
            }

            /* renamed from: a */
            public final void m214081a(InterfaceC2021k EgdsCarouselWithCustomOverlay, int i14, int i15, Integer num, InterfaceC3048a interfaceC3048a, int i16) {
                Intrinsics.checkNotNullParameter(EgdsCarouselWithCustomOverlay, "$this$EgdsCarouselWithCustomOverlay");
                if ((i16 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 8209) == 8208 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1207511694, i16, -1, "com.eg.shareduicomponents.lodging.gallery.PropertyGalleryFullScreenView.<anonymous>.<anonymous> (PropertyGalleryFullScreen.kt:201)");
                }
                this.f272987d.invoke(new AbstractC57466a.b(i14));
                C68226j0.m214018D(this.f272989f, i14);
                C68226j0.m214056n(this.f272988e, this.f272987d, null, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function6
            /* renamed from: p */
            public /* bridge */ /* synthetic */ Unit mo10115p(InterfaceC2021k interfaceC2021k, Integer num, Integer num2, Integer num3, InterfaceC3048a interfaceC3048a, Integer num4) {
                m214081a(interfaceC2021k, num.intValue(), num2.intValue(), num3, interfaceC3048a, num4.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC54975x enumC54975x, Function1<? super Integer, Unit> function1, InterfaceC53434f1 interfaceC53434f1, String str, List<ImageCarouselData> list, int i14, PagerState pagerState, Function1<? super Integer, Unit> function12, InterfaceC53449i1<EnumC37810k> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, boolean z14, boolean z15, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC57466a, Unit> function13, C70663lj c70663lj) {
            this.f272967d = enumC54975x;
            this.f272968e = function1;
            this.f272969f = interfaceC53434f1;
            this.f272970g = str;
            this.f272971h = list;
            this.f272972i = i14;
            this.f272973j = pagerState;
            this.f272974k = function12;
            this.f272975l = interfaceC53449i1;
            this.f272976m = interfaceC53449i12;
            this.f272977n = z14;
            this.f272978o = z15;
            this.f272979p = interfaceC74590v;
            this.f272980q = function13;
        }

        /* renamed from: m */
        public static final Unit m214073m(Function1 function1, InterfaceC53434f1 interfaceC53434f1) {
            function1.invoke(Integer.valueOf(C68226j0.m214017C(interfaceC53434f1)));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m214074n(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m214075r(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "propertyGalleryFullScreen");
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241448d());
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m214076v(Function1 function1, int i14) {
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214077k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m214077k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1581663847, i14, -1, "com.eg.shareduicomponents.lodging.gallery.PropertyGalleryFullScreenView.<anonymous> (PropertyGalleryFullScreen.kt:135)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM13892a = C3274k.m13892a(C3519q2.m15206a(companion, "TOOLBAR"), 1.0f);
            EnumC54975x enumC54975x = this.f272967d;
            interfaceC3048a.mo12271u(1414537425);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f272968e) | interfaceC3048a.mo12268t(this.f272969f);
            final Function1<Integer, Unit> function1 = this.f272968e;
            final InterfaceC53434f1 interfaceC53434f1 = this.f272969f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sc2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68226j0.a.m214073m(function1, interfaceC53434f1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C68226j0.m214062t(modifierM13892a, enumC54975x, (Function0) objMo12199O, interfaceC3048a, 6, 0);
            interfaceC3048a.mo12271u(1414543216);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sc2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68226j0.a.m214074n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion, true, (Function1) objMo12199O2);
            interfaceC3048a.mo12271u(1414544726);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f272970g);
            final String str = this.f272970g;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: sc2.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68226j0.a.m214075r(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O3);
            EnumC37810k enumC37810kM214027M = C68226j0.m214027M(this.f272975l);
            boolean zM214025K = C68226j0.m214025K(this.f272976m);
            boolean zM214025K2 = C68226j0.m214025K(this.f272976m);
            List<ImageCarouselData> list = this.f272971h;
            int i15 = this.f272972i;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1371987221, true, new C90124a(list, this.f272977n, this.f272978o, this.f272979p, this.f272976m, this.f272975l), interfaceC3048a, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(1207511694, true, new b(this.f272980q, this.f272978o, null, this.f272969f), interfaceC3048a, 54);
            PagerState pagerState = this.f272973j;
            interfaceC3048a.mo12271u(1414621762);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f272974k);
            final Function1<Integer, Unit> function12 = this.f272974k;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: sc2.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68226j0.a.m214076v(function12, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C37809j.m113203h(modifierM241495c, list, i15, null, interfaceC76973aM241308e, enumC37810kM214027M, zM214025K, zM214025K2, interfaceC76973aM241308e2, null, pagerState, (Function1) objMo12199O4, interfaceC3048a, 100687872, 0, 520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m214015A(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m214016B(InterfaceC53449i1<EnumC37810k> interfaceC53449i1, EnumC37810k enumC37810k) {
        interfaceC53449i1.setValue(enumC37810k);
    }

    /* renamed from: C */
    public static final int m214017C(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: D */
    public static final void m214018D(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: E */
    public static final int m214019E(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: F */
    public static final void m214020F(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: G */
    public static final Unit m214021G(Function1 function1, List list, Integer num, Integer num2, List list2, String str, boolean z14, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, int i14) {
        InterfaceC53434f1 interfaceC53434f13;
        if (m214017C(interfaceC53434f1) != i14) {
            interfaceC53434f13 = interfaceC53434f12;
            m214020F(interfaceC53434f13, m214017C(interfaceC53434f1));
            m214018D(interfaceC53434f1, i14);
        } else {
            interfaceC53434f13 = interfaceC53434f12;
        }
        if (m214019E(interfaceC53434f13) != -1) {
            boolean z15 = i14 > m214019E(interfaceC53434f13);
            function1.invoke(new AbstractC57466a.a(i14, z15 ? "right" : "left"));
            int size = list.size();
            m214044b0(z15, i14, str, Integer.valueOf(size), ((ImageCarouselData) list.get(i14)).getAnalytics(), z14, num != null ? num.intValue() : 0, num2 != null ? num2.intValue() : 0, list2 != null ? (CarouselImageTrackingData) list2.get(i14) : null, function1);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m214022H(Modifier modifier, String str, List list, List list2, int i14, boolean z14, boolean z15, Integer num, Integer num2, Function1 function1, EnumC54975x enumC54975x, C70663lj c70663lj, Function1 function12, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m214068z(modifier, str, list, list2, i14, z14, z15, num, num2, function1, enumC54975x, c70663lj, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m214023I(AbstractC57466a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m214024J(Modifier modifier, String str, List list, List list2, int i14, boolean z14, boolean z15, Integer num, Integer num2, Function1 function1, EnumC54975x enumC54975x, C70663lj c70663lj, Function1 function12, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m214068z(modifier, str, list, list2, i14, z14, z15, num, num2, function1, enumC54975x, c70663lj, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final boolean m214025K(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: L */
    public static final void m214026L(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public static final EnumC37810k m214027M(InterfaceC53449i1<EnumC37810k> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    @NotNull
    /* renamed from: W */
    public static final String m214037W(@NotNull String referrerId, @NotNull String extraAnalyticsData, int i14, int i15) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(extraAnalyticsData, "extraAnalyticsData");
        return referrerId + ".MediaGallery." + i14 + TypeaheadConstants.DOT_VALUE + i15 + TypeaheadConstants.DOT_VALUE + extraAnalyticsData;
    }

    @NotNull
    /* renamed from: X */
    public static final String m214038X(int i14, int i15, String str, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1248466979);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1248466979, i16, -1, "com.eg.shareduicomponents.lodging.gallery.getCarouselContentDescription (PropertyGalleryFullScreen.kt:428)");
        }
        String strM223056a = C71330i.m223056a(C9324R.plurals.image_gallery_overlay_photo_counter, i15, new Object[]{Integer.valueOf(i15 == 0 ? 0 : i14 + 1), Integer.valueOf(i15)}, interfaceC3048a, i16 & 112);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(strM223056a);
        if (str != null) {
            sb4.append(" " + str);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    /* renamed from: Y */
    public static final PropertyGalleryAnalyticsData m214039Y(int i14, String str, Integer num, CarouselImageTrackingData carouselImageTrackingData, String str2, String str3, PropertyGalleryAnalyticsData.a aVar) {
        return new PropertyGalleryAnalyticsData(str2, str, str3, Integer.valueOf(i14), num, null, carouselImageTrackingData, aVar, 32, null);
    }

    @NotNull
    /* renamed from: Z */
    public static final String m214040Z(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(256756427);
        if (C3049b.m12463J()) {
            C3049b.m12472S(256756427, i16, -1, "com.eg.shareduicomponents.lodging.gallery.getImageCounterText (PropertyGalleryFullScreen.kt:392)");
        }
        String str = (i14 + 1) + AgentHeaderCreator.AGENT_DIVIDER + i15;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* renamed from: a0 */
    public static final void m214042a0(@NotNull InterfaceC74590v interfaceC74590v, @NotNull C72096b event) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC74590v.a.m234672f(interfaceC74590v, event.getEventName(), event.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), null, event.m224967c(), 4, null);
    }

    /* renamed from: b0 */
    public static final void m214044b0(boolean z14, int i14, String str, Integer num, ClientSideAnalytics clientSideAnalytics, boolean z15, int i15, int i16, CarouselImageTrackingData carouselImageTrackingData, @NotNull Function1<? super AbstractC57466a, Unit> actionHandler) {
        String eventName;
        String referrerId;
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        C72096b c72096bM224957h = z14 ? C72095a.f289039a.m224957h(i14) : C72095a.f289039a.m224956g(i14);
        if (z15) {
            if (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) {
                referrerId = "";
            }
            eventName = m214037W(referrerId, "click" + (z14 ? "Right" : "Left") + TypeaheadConstants.DOT_VALUE + i14, i15, i16);
        } else {
            eventName = c72096bM224957h.getEventName();
        }
        actionHandler.invoke(new AbstractC57466a.c(m214039Y(i14, str, num, carouselImageTrackingData, eventName, z15 ? clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null : c72096bM224957h.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), z15 ? PropertyGalleryAnalyticsData.a.f316606h : PropertyGalleryAnalyticsData.a.f316605g)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214056n(boolean r24, kotlin.jvm.functions.Function1<? super of2.AbstractC57466a, kotlin.Unit> r25, final sy.C70663lj r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sc2.C68226j0.m214056n(boolean, kotlin.jvm.functions.Function1, sy.lj, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m214057o(AbstractC57466a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m214058p(InterfaceC74590v interfaceC74590v, C70663lj c70663lj, Function1 function1, boolean z14) {
        C68042r.m213549l(interfaceC74590v, C68207a.m214014a(c70663lj, true));
        function1.invoke(new AbstractC57466a.d(z14));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m214059q(boolean z14, Function1 function1, C70663lj c70663lj, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214056n(z14, function1, c70663lj, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m214060r(final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-421247043);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-421247043, i16, -1, "com.eg.shareduicomponents.lodging.gallery.GalleryContainer (PropertyGalleryFullScreen.kt:222)");
            }
            if (((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).orientation == 2) {
                interfaceC3048aMo12172C.mo12271u(-1403815674);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1403747133);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sc2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68226j0.m214061s(modifier, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m214061s(Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214060r(modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214062t(androidx.compose.p019ui.Modifier r19, nd3.EnumC54975x r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sc2.C68226j0.m214062t(androidx.compose.ui.Modifier, nd3.x, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m214063u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m214064v(Modifier modifier, EnumC54975x enumC54975x, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214062t(modifier, enumC54975x, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0109  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214065w(androidx.compose.p019ui.Modifier r29, final nq1.ImageCarouselData r30, final int r31, final boolean r32, final boolean r33, boolean r34, final int r35, kotlin.jvm.functions.Function1<? super nq1.AbstractC55875h0, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sc2.C68226j0.m214065w(androidx.compose.ui.Modifier, nq1.b, int, boolean, boolean, boolean, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m214066x(AbstractC55875h0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m214067y(Modifier modifier, ImageCarouselData imageCarouselData, int i14, boolean z14, boolean z15, boolean z16, int i15, Function1 function1, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m214065w(modifier, imageCarouselData, i14, z14, z15, z16, i15, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214068z(androidx.compose.p019ui.Modifier r37, java.lang.String r38, java.util.List<nq1.CarouselImageTrackingData> r39, final java.util.List<nq1.ImageCarouselData> r40, int r41, boolean r42, boolean r43, java.lang.Integer r44, java.lang.Integer r45, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r46, nd3.EnumC54975x r47, sy.C70663lj r48, kotlin.jvm.functions.Function1<? super of2.AbstractC57466a, kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sc2.C68226j0.m214068z(androidx.compose.ui.Modifier, java.lang.String, java.util.List, java.util.List, int, boolean, boolean, java.lang.Integer, java.lang.Integer, kotlin.jvm.functions.Function1, nd3.x, sy.lj, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }
}
