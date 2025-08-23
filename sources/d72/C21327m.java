package d72;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d72.C21327m;
import ge.DiscoverMoreItem;
import ge.EgdsCardCarouselItem;
import ge.EgdsCarousel;
import ge.EgdsHeading;
import ge.EgdsImageLink;
import ge.EgdsImageLinkCard;
import ge.HomeCarouselItem;
import ge.PropertyTypesOffersAction;
import java.util.List;
import java.util.Set;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md0.q33;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollItemSpacingStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81402e;
import p724x1.SpanStyle;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qq1.C62931l;
import qr1.C62963h;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xa3.C81911b;
import yt.PropertyTypesCarouselQuery;

/* compiled from: PropertyTypesCarousel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aT\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\\\u0010\u0016\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001aj\u0010\u001f\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010\"\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010!\u001a\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\"\u0010#\"\u001a\u0010&\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u001a\u0010(\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%\"\u001a\u0010*\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010%\"\u001c\u0010,\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010%\"\u001a\u0010.\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010%\"\u001a\u00100\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%\"\u001a\u00102\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010%\"\u001a\u00104\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010%\"\u001a\u0010\u0018\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010%\"\u001c\u00109\u001a\u0004\u0018\u000106*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\"\u001c\u0010;\u001a\u0004\u0018\u000106*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u00108\"\u001a\u0010=\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010%\"\u001a\u0010?\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010%\"\u001c\u0010A\u001a\u0004\u0018\u000106*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u00108\"\u001a\u0010C\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010%\"\u001a\u0010E\u001a\u00020\u0014*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010%\"\u001c\u0010I\u001a\u0004\u0018\u00010F*\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006L²\u0006\u000e\u0010J\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010K\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lyt/a$e;", "propertyTypesCarouselFragment", "Ln0/i1;", "", "loadImageFailedCount", "Lkotlin/Function1;", "Ld72/b;", "Lkotlin/ParameterName;", "name", "propertyTypeAction", "", "onItemClicked", "s", "(Landroidx/compose/ui/Modifier;Lyt/a$e;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lge/z1$a;", "items", "", "", "failedImageUrls", "h", "(Ln0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Landroidx/compose/runtime/a;I)V", "title", "u", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "item", "", "isDiscoverMoreItem", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "j", "(Lge/z1$a;Ln0/i1;Ljava/util/Set;ZILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "url", "f0", "(Ljava/util/Set;Ljava/lang/String;Ln0/i1;)V", "S", "(Lge/z1$a;)Ljava/lang/String;", "discoverImageUrl", "R", "discoverImageDescription", "T", "discoverNavigationUrl", "Q", "discoverIcon", "U", "discoverTitle", "c0", "imageUrl", "b0", "imageDescription", "d0", "navigationUrl", "e0", "Lke/l;", "O", "(Lge/z1$a;)Lke/l;", "clientSideAnalytics", "P", "discoverClientSideAnalytics", "a0", "homeItemTitle", "Z", "homeItemNavigationUrl", "W", "homeItemAnalytics", "Y", "homeItemImageUrl", "X", "homeItemImageDescription", "Lge/gc;", "V", "(Lge/z1$a;)Lge/gc;", "homeItemAction", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d72.m */
/* loaded from: classes19.dex */
public final class C21327m {

    /* compiled from: PropertyTypesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d72.m$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EgdsCarousel.Item> f73571d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f73572e;

        /* renamed from: f */
        public final /* synthetic */ Set<String> f73573f;

        /* renamed from: g */
        public final /* synthetic */ Function1<PropertyTypeAction, Unit> f73574g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<EgdsCarousel.Item> list, InterfaceC53449i1<Integer> interfaceC53449i1, Set<String> set, Function1<? super PropertyTypeAction, Unit> function1) {
            this.f73571d = list;
            this.f73572e = interfaceC53449i1;
            this.f73573f = set;
            this.f73574g = function1;
        }

        /* renamed from: a */
        public final void m62690a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1393688406, i15, -1, "com.eg.shareduicomponents.globalnav.propertytypes.ImageBasedCarouselContent.<anonymous>.<anonymous> (PropertyTypesCarousel.kt:127)");
            }
            EgdsCarousel.Item item = (EgdsCarousel.Item) CollectionsKt.m123365x0(this.f73571d, i14);
            C21327m.m62673j(item, this.f73572e, this.f73573f, (item != null ? item.getDiscoverMoreItem() : null) != null, i14, this.f73574g, interfaceC3048a, (i15 << 9) & 57344, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m62690a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyTypesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: d72.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f73575d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<String> f73576e;

        /* renamed from: f */
        public final /* synthetic */ EgdsCarousel.Item f73577f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<String> f73578g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<String> f73579h;

        /* renamed from: i */
        public final /* synthetic */ Ref.ObjectRef<ClientSideAnalytics> f73580i;

        /* renamed from: j */
        public final /* synthetic */ Ref.ObjectRef<String> f73581j;

        /* renamed from: k */
        public final /* synthetic */ Ref.ObjectRef<String> f73582k;

        /* renamed from: l */
        public final /* synthetic */ Ref.ObjectRef<q33> f73583l;

        /* renamed from: m */
        public final /* synthetic */ Set<String> f73584m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Integer> f73585n;

        /* compiled from: PropertyTypesCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: d72.m$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<String> f73586d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef<String> f73587e;

            /* renamed from: f */
            public final /* synthetic */ Set<String> f73588f;

            /* renamed from: g */
            public final /* synthetic */ EgdsCarousel.Item f73589g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Integer> f73590h;

            public a(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Set<String> set, EgdsCarousel.Item item, InterfaceC53449i1<Integer> interfaceC53449i1) {
                this.f73586d = objectRef;
                this.f73587e = objectRef2;
                this.f73588f = set;
                this.f73589g = item;
                this.f73590h = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m62697h(Set set, EgdsCarousel.Item item, InterfaceC53449i1 interfaceC53449i1) {
                C21327m.m62669f0(set, C21327m.m62650S(item), interfaceC53449i1);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m62698g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-140794174, i14, -1, "com.eg.shareduicomponents.globalnav.propertytypes.PropertyTypeImageBasedContent.<anonymous>.<anonymous> (PropertyTypesCarousel.kt:222)");
                }
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "PTCarouselImage");
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f73586d.f160328d, false, null, false, 14, null);
                EnumC62199a enumC62199a = EnumC62199a.f247573j;
                AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
                String str = this.f73587e.f160328d;
                interfaceC3048a.mo12271u(-2135028993);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f73588f) | interfaceC3048a.mo12203Q(this.f73589g) | interfaceC3048a.mo12268t(this.f73590h);
                final Set<String> set = this.f73588f;
                final EgdsCarousel.Item item = this.f73589g;
                final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f73590h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: d72.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21327m.b.a.m62697h(set, item, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18399a0.m45666b(remote, modifierM15206a, str, fillMaxWidth, enumC62199a, null, null, 0, false, null, null, (Function0) objMo12199O, null, interfaceC3048a, 24624, 0, 6112);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m62698g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: PropertyTypesCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: d72.m$b$b, reason: collision with other inner class name */
        public static final class C89625b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<String> f73591d;

            public C89625b(Ref.ObjectRef<String> objectRef) {
                this.f73591d = objectRef;
            }

            /* renamed from: a */
            public final void m62699a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(444885040, i14, -1, "com.eg.shareduicomponents.globalnav.propertytypes.PropertyTypeImageBasedContent.<anonymous>.<anonymous>.<anonymous> (PropertyTypesCarousel.kt:314)");
                }
                C18465v0.m46469b(C81402e.m257540b(this.f73591d.f160328d, new SpanStyle(Color.INSTANCE.m13139i(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null), null, 4, null), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "PTCarouselImageText"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048a, (AbstractC52073a.d.f208128f << 3) | 28032, 32);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m62699a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(boolean z14, Ref.ObjectRef<String> objectRef, EgdsCarousel.Item item, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<ClientSideAnalytics> objectRef4, Ref.ObjectRef<String> objectRef5, Ref.ObjectRef<String> objectRef6, Ref.ObjectRef<q33> objectRef7, Set<String> set, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f73575d = z14;
            this.f73576e = objectRef;
            this.f73577f = item;
            this.f73578g = objectRef2;
            this.f73579h = objectRef3;
            this.f73580i = objectRef4;
            this.f73581j = objectRef5;
            this.f73582k = objectRef6;
            this.f73583l = objectRef7;
            this.f73584m = set;
            this.f73585n = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m62693i(Set set, EgdsCarousel.Item item, InterfaceC53449i1 interfaceC53449i1) {
            C21327m.m62669f0(set, C21327m.m62663c0(item), interfaceC53449i1);
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: k */
        public static final Unit m62694k(Ref.ObjectRef objectRef, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, (String) objectRef.f160328d);
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v14, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v16, types: [T, ke.l] */
        /* JADX WARN: Type inference failed for: r2v18, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v10, types: [T, ke.l] */
        /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v26, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v28, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v30, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v32, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v34, types: [T, ke.l] */
        /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v8, types: [T, java.lang.String] */
        /* renamed from: h */
        public final void m62695h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1940232315, i14, -1, "com.eg.shareduicomponents.globalnav.propertytypes.PropertyTypeImageBasedContent.<anonymous> (PropertyTypesCarousel.kt:209)");
            }
            if (this.f73575d) {
                interfaceC3048a.mo12271u(-1619395593);
                this.f73576e.f160328d = C21327m.m62650S(this.f73577f);
                this.f73578g.f160328d = C21327m.m62649R(this.f73577f);
                this.f73579h.f160328d = C21327m.m62651T(this.f73577f);
                this.f73580i.f160328d = C21327m.m62647P(this.f73577f);
                String strM62648Q = C21327m.m62648Q(this.f73577f);
                this.f73581j.f160328d = C21327m.m62652U(this.f73577f);
                AbstractC6422c.c cVar = AbstractC6422c.c.f33429a;
                Modifier.Companion companion = Modifier.INSTANCE;
                C81911b.m259384a(cVar, C3080h.m12843a(C2043r1.m7571f(companion, 0.0f, 1, null), C2329e.m8720d(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b))), C76975c.m241308e(-140794174, true, new a(this.f73576e, this.f73578g, this.f73584m, this.f73577f, this.f73585n), interfaceC3048a, 54), interfaceC3048a, AbstractC6422c.c.f33430b | 384, 0);
                Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                Ref.ObjectRef<String> objectRef = this.f73581j;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
                interfaceC3048a.mo12271u(-2135009242);
                Integer numM195972m = strM62648Q == null ? null : C62963h.m195972m(strM62648Q, null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-2135008367);
                if (numM195972m != null) {
                    C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237979j, C3519q2.m15206a(companion, "PTCarouselDiscoverMoreIcon"), null, Integer.valueOf(C18515R.color.neutral__white), interfaceC3048a, 432, 8);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46469b(C81402e.m257540b(objectRef.f160328d, new SpanStyle(Color.INSTANCE.m13139i(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null), null, 4, null), new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "PTCarouselImageText"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048a, (AbstractC52073a.d.f208128f << 3) | 28032, 32);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1616563681);
                EgdsCarousel.Item item = this.f73577f;
                if ((item != null ? item.getHomeCarouselItem() : null) != null) {
                    this.f73576e.f160328d = C21327m.m62656Y(this.f73577f);
                    this.f73578g.f160328d = C21327m.m62655X(this.f73577f);
                    this.f73579h.f160328d = C21327m.m62657Z(this.f73577f);
                    this.f73581j.f160328d = C21327m.m62659a0(this.f73577f);
                    this.f73580i.f160328d = C21327m.m62654W(this.f73577f);
                    Ref.ObjectRef<String> objectRef2 = this.f73582k;
                    PropertyTypesOffersAction propertyTypesOffersActionM62653V = C21327m.m62653V(this.f73577f);
                    objectRef2.f160328d = propertyTypesOffersActionM62653V != null ? propertyTypesOffersActionM62653V.getPropertyTypesContext() : 0;
                    Ref.ObjectRef<q33> objectRef3 = this.f73583l;
                    PropertyTypesOffersAction propertyTypesOffersActionM62653V2 = C21327m.m62653V(this.f73577f);
                    objectRef3.f160328d = propertyTypesOffersActionM62653V2 != null ? propertyTypesOffersActionM62653V2.getView() : 0;
                } else {
                    this.f73576e.f160328d = C21327m.m62663c0(this.f73577f);
                    this.f73578g.f160328d = C21327m.m62661b0(this.f73577f);
                    this.f73579h.f160328d = C21327m.m62665d0(this.f73577f);
                    this.f73581j.f160328d = C21327m.m62667e0(this.f73577f);
                    this.f73580i.f160328d = C21327m.m62646O(this.f73577f);
                    this.f73582k.f160328d = null;
                    this.f73583l.f160328d = null;
                }
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion3, 0.0f, 1, null), "PTCarouselImage");
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f73576e.f160328d, false, null, false, 14, null);
                EnumC62199a enumC62199a = EnumC62199a.f247573j;
                AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
                String str = this.f73578g.f160328d;
                interfaceC3048a.mo12271u(-1576125568);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f73584m) | interfaceC3048a.mo12203Q(this.f73577f) | interfaceC3048a.mo12268t(this.f73585n);
                final Set<String> set = this.f73584m;
                final EgdsCarousel.Item item2 = this.f73577f;
                final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f73585n;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: d72.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21327m.b.m62693i(set, item2, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18399a0.m45666b(remote, modifierM15206a, str, fillMaxWidth, enumC62199a, null, null, 0, false, null, null, (Function0) objMo12199O, null, interfaceC3048a, 24624, 0, 6112);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM12843a = C3080h.m12843a(companion3, C2329e.m8720d(c18518c.m48112A5(interfaceC3048a, i15)));
                final Ref.ObjectRef<String> objectRef4 = this.f73578g;
                Modifier modifierM7574i = C2043r1.m7574i(C77028m.m241498f(modifierM12843a, false, new Function1() { // from class: d72.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21327m.b.m62694k(objectRef4, (InterfaceC77038w) obj);
                    }
                }, 1, null), C42759h.m134762p(50));
                C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
                Ref.ObjectRef<String> objectRef5 = this.f73581j;
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(mVarM7420a, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 6);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7574i);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(444885040, true, new C89625b(objectRef5), interfaceC3048a, 54))), C3080h.m12843a(C2043r1.m7571f(companion3, 0.0f, 1, null), C2329e.m8720d(c18518c.m48112A5(interfaceC3048a, i15))), null, interfaceC3048a, AbstractC6422c.a.f33425b, 4);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m62695h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: O */
    public static final ClientSideAnalytics m62646O(EgdsCarousel.Item item) {
        EgdsCardCarouselItem egdsCardCarouselItem;
        EgdsCardCarouselItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        if (item == null || (egdsCardCarouselItem = item.getEgdsCardCarouselItem()) == null || (card = egdsCardCarouselItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: P */
    public static final ClientSideAnalytics m62647P(EgdsCarousel.Item item) {
        DiscoverMoreItem discoverMoreItem;
        DiscoverMoreItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        if (item == null || (discoverMoreItem = item.getDiscoverMoreItem()) == null || (card = discoverMoreItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: Q */
    public static final String m62648Q(EgdsCarousel.Item item) {
        DiscoverMoreItem discoverMoreItem;
        DiscoverMoreItem.Icon icon;
        Icon icon2;
        if (item == null || (discoverMoreItem = item.getDiscoverMoreItem()) == null || (icon = discoverMoreItem.getIcon()) == null || (icon2 = icon.getIcon()) == null) {
            return null;
        }
        return icon2.getToken();
    }

    /* renamed from: R */
    public static final String m62649R(EgdsCarousel.Item item) {
        DiscoverMoreItem discoverMoreItem;
        DiscoverMoreItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        String accessibility;
        return (item == null || (discoverMoreItem = item.getDiscoverMoreItem()) == null || (card = discoverMoreItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (accessibility = uiLinkAction.getAccessibility()) == null) ? "" : accessibility;
    }

    /* renamed from: S */
    public static final String m62650S(EgdsCarousel.Item item) {
        DiscoverMoreItem discoverMoreItem;
        DiscoverMoreItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Image image;
        Image image2;
        String strM120543g;
        return (item == null || (discoverMoreItem = item.getDiscoverMoreItem()) == null || (card = discoverMoreItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (image = egdsImageLink.getImage()) == null || (image2 = image.getImage()) == null || (strM120543g = image2.m120543g()) == null) ? "" : strM120543g;
    }

    /* renamed from: T */
    public static final String m62651T(EgdsCarousel.Item item) {
        DiscoverMoreItem discoverMoreItem;
        DiscoverMoreItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        String value;
        return (item == null || (discoverMoreItem = item.getDiscoverMoreItem()) == null || (card = discoverMoreItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (value = uri.getValue()) == null) ? "" : value;
    }

    /* renamed from: U */
    public static final String m62652U(EgdsCarousel.Item item) {
        DiscoverMoreItem discoverMoreItem;
        DiscoverMoreItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        String title;
        return (item == null || (discoverMoreItem = item.getDiscoverMoreItem()) == null || (card = discoverMoreItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (title = egdsImageLinkCard.getTitle()) == null) ? "" : title;
    }

    /* renamed from: V */
    public static final PropertyTypesOffersAction m62653V(EgdsCarousel.Item item) {
        HomeCarouselItem homeCarouselItem;
        HomeCarouselItem.HomeAction homeAction;
        if (item == null || (homeCarouselItem = item.getHomeCarouselItem()) == null || (homeAction = homeCarouselItem.getHomeAction()) == null) {
            return null;
        }
        return homeAction.getPropertyTypesOffersAction();
    }

    /* renamed from: W */
    public static final ClientSideAnalytics m62654W(EgdsCarousel.Item item) {
        HomeCarouselItem homeCarouselItem;
        HomeCarouselItem.EgdsCard egdsCard;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        if (item == null || (homeCarouselItem = item.getHomeCarouselItem()) == null || (egdsCard = homeCarouselItem.getEgdsCard()) == null || (egdsImageLinkCard = egdsCard.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: X */
    public static final String m62655X(EgdsCarousel.Item item) {
        HomeCarouselItem homeCarouselItem;
        HomeCarouselItem.EgdsCard egdsCard;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        String accessibility;
        return (item == null || (homeCarouselItem = item.getHomeCarouselItem()) == null || (egdsCard = homeCarouselItem.getEgdsCard()) == null || (egdsImageLinkCard = egdsCard.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (accessibility = uiLinkAction.getAccessibility()) == null) ? "" : accessibility;
    }

    /* renamed from: Y */
    public static final String m62656Y(EgdsCarousel.Item item) {
        HomeCarouselItem homeCarouselItem;
        HomeCarouselItem.EgdsCard egdsCard;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Image image;
        Image image2;
        String strM120543g;
        return (item == null || (homeCarouselItem = item.getHomeCarouselItem()) == null || (egdsCard = homeCarouselItem.getEgdsCard()) == null || (egdsImageLinkCard = egdsCard.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (image = egdsImageLink.getImage()) == null || (image2 = image.getImage()) == null || (strM120543g = image2.m120543g()) == null) ? "" : strM120543g;
    }

    /* renamed from: Z */
    public static final String m62657Z(EgdsCarousel.Item item) {
        HomeCarouselItem homeCarouselItem;
        HomeCarouselItem.EgdsCard egdsCard;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        String value;
        return (item == null || (homeCarouselItem = item.getHomeCarouselItem()) == null || (egdsCard = homeCarouselItem.getEgdsCard()) == null || (egdsImageLinkCard = egdsCard.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (value = uri.getValue()) == null) ? "" : value;
    }

    /* renamed from: a0 */
    public static final String m62659a0(EgdsCarousel.Item item) {
        HomeCarouselItem homeCarouselItem;
        HomeCarouselItem.EgdsCard egdsCard;
        EgdsImageLinkCard egdsImageLinkCard;
        String title;
        return (item == null || (homeCarouselItem = item.getHomeCarouselItem()) == null || (egdsCard = homeCarouselItem.getEgdsCard()) == null || (egdsImageLinkCard = egdsCard.getEgdsImageLinkCard()) == null || (title = egdsImageLinkCard.getTitle()) == null) ? "" : title;
    }

    /* renamed from: b0 */
    public static final String m62661b0(EgdsCarousel.Item item) {
        EgdsCardCarouselItem egdsCardCarouselItem;
        EgdsCardCarouselItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        String accessibility;
        return (item == null || (egdsCardCarouselItem = item.getEgdsCardCarouselItem()) == null || (card = egdsCardCarouselItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (accessibility = uiLinkAction.getAccessibility()) == null) ? "" : accessibility;
    }

    /* renamed from: c0 */
    public static final String m62663c0(EgdsCarousel.Item item) {
        EgdsCardCarouselItem egdsCardCarouselItem;
        EgdsCardCarouselItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Image image;
        Image image2;
        String strM120543g;
        return (item == null || (egdsCardCarouselItem = item.getEgdsCardCarouselItem()) == null || (card = egdsCardCarouselItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (image = egdsImageLink.getImage()) == null || (image2 = image.getImage()) == null || (strM120543g = image2.m120543g()) == null) ? "" : strM120543g;
    }

    /* renamed from: d0 */
    public static final String m62665d0(EgdsCarousel.Item item) {
        EgdsCardCarouselItem egdsCardCarouselItem;
        EgdsCardCarouselItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        String value;
        return (item == null || (egdsCardCarouselItem = item.getEgdsCardCarouselItem()) == null || (card = egdsCardCarouselItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (link = egdsImageLinkCard.getLink()) == null || (egdsImageLink = link.getEgdsImageLink()) == null || (action = egdsImageLink.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (value = uri.getValue()) == null) ? "" : value;
    }

    /* renamed from: e0 */
    public static final String m62667e0(EgdsCarousel.Item item) {
        EgdsCardCarouselItem egdsCardCarouselItem;
        EgdsCardCarouselItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        String title;
        return (item == null || (egdsCardCarouselItem = item.getEgdsCardCarouselItem()) == null || (card = egdsCardCarouselItem.getCard()) == null || (egdsImageLinkCard = card.getEgdsImageLinkCard()) == null || (title = egdsImageLinkCard.getTitle()) == null) ? "" : title;
    }

    /* renamed from: f0 */
    public static final void m62669f0(Set<String> set, String str, InterfaceC53449i1<Integer> interfaceC53449i1) {
        int size = set.size();
        set.add(str);
        if (size != set.size()) {
            interfaceC53449i1.setValue(Integer.valueOf(set.size()));
        }
    }

    /* renamed from: h */
    public static final void m62671h(final InterfaceC53449i1<Integer> interfaceC53449i1, final List<EgdsCarousel.Item> list, final Function1<? super PropertyTypeAction, Unit> function1, final Set<String> set, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1804366295);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(set) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1804366295, i15, -1, "com.eg.shareduicomponents.globalnav.propertytypes.ImageBasedCarouselContent (PropertyTypesCarousel.kt:101)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i16);
            float fM48144E5 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146582g(list.size(), companion, null, new CarouselFreeScrollItemSpacingStyle(fM48120B5, fM48120B5, fM48120B5, null), new CarouselFreeScrollVisibleItemStyle(2, 3, 5), null, new AbstractC53901a.a(fM48144E5, fM48144E5, fM48144E5, null), null, false, false, null, null, null, null, C76975c.m241308e(1393688406, true, new a(list, interfaceC53449i1, set, function1), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollItemSpacingStyle.f216060d << 9) | 100663344 | (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (AbstractC53901a.a.f216054e << 18), 24576, 16036);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d72.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21327m.m62672i(interfaceC53449i1, list, function1, set, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m62672i(InterfaceC53449i1 interfaceC53449i1, List list, Function1 function1, Set set, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62671h(interfaceC53449i1, list, function1, set, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m62673j(final ge.EgdsCarousel.Item r35, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Integer> r36, @org.jetbrains.annotations.NotNull final java.util.Set<java.lang.String> r37, boolean r38, final int r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super d72.PropertyTypeAction, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d72.C21327m.m62673j(ge.z1$a, n0.i1, java.util.Set, boolean, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final void m62674k(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: l */
    public static final Unit m62675l(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m62674k(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m62680q(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m62676m(boolean z14, EgdsCarousel.Item item, InterfaceC74590v interfaceC74590v) {
        EgdsCardCarouselItem egdsCardCarouselItem;
        EgdsCardCarouselItem.Card card;
        EgdsImageLinkCard egdsImageLinkCard;
        EgdsImageLinkCard.Link link;
        EgdsImageLink egdsImageLink;
        EgdsImageLink.Image image;
        Image image2;
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics;
        DiscoverMoreItem discoverMoreItem;
        DiscoverMoreItem.Card card2;
        EgdsImageLinkCard egdsImageLinkCard2;
        EgdsImageLinkCard.Link link2;
        EgdsImageLink egdsImageLink2;
        EgdsImageLink.Image image3;
        Image image4;
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics2;
        ClientSideAnalytics clientSideAnalytics = null;
        if (z14) {
            if (item != null && (discoverMoreItem = item.getDiscoverMoreItem()) != null && (card2 = discoverMoreItem.getCard()) != null && (egdsImageLinkCard2 = card2.getEgdsImageLinkCard()) != null && (link2 = egdsImageLinkCard2.getLink()) != null && (egdsImageLink2 = link2.getEgdsImageLink()) != null && (image3 = egdsImageLink2.getImage()) != null && (image4 = image3.getImage()) != null && (thumbnailClickAnalytics2 = image4.getThumbnailClickAnalytics()) != null) {
                clientSideAnalytics = thumbnailClickAnalytics2.getClientSideAnalytics();
            }
        } else if (item != null && (egdsCardCarouselItem = item.getEgdsCardCarouselItem()) != null && (card = egdsCardCarouselItem.getCard()) != null && (egdsImageLinkCard = card.getEgdsImageLinkCard()) != null && (link = egdsImageLinkCard.getLink()) != null && (egdsImageLink = link.getEgdsImageLink()) != null && (image = egdsImageLink.getImage()) != null && (image2 = image.getImage()) != null && (thumbnailClickAnalytics = image2.getThumbnailClickAnalytics()) != null) {
            clientSideAnalytics = thumbnailClickAnalytics.getClientSideAnalytics();
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static final Unit m62677n(Ref.ObjectRef objectRef, Function1 function1, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4) {
        ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) objectRef.f160328d;
        if (clientSideAnalytics != null) {
            function1.invoke(new PropertyTypeAction((String) objectRef2.f160328d, clientSideAnalytics, (String) objectRef3.f160328d, (q33) objectRef4.f160328d));
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m62678o(EgdsCarousel.Item item, InterfaceC53449i1 interfaceC53449i1, Set set, boolean z14, int i14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m62673j(item, interfaceC53449i1, set, z14, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final int m62679p(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: q */
    public static final void m62680q(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: r */
    public static final int m62681r(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018e  */
    @android.annotation.SuppressLint({"UnrememberedMutableState"})
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m62682s(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final yt.PropertyTypesCarouselQuery.PropertyTypesCarousel r19, kotlin.InterfaceC53449i1<java.lang.Integer> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super d72.PropertyTypeAction, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d72.C21327m.m62682s(androidx.compose.ui.Modifier, yt.a$e, n0.i1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m62683t(Modifier modifier, PropertyTypesCarouselQuery.PropertyTypesCarousel propertyTypesCarousel, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m62682s(modifier, propertyTypesCarousel, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m62684u(@NotNull final String title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1807280750);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1807280750, i15, -1, "com.eg.shareduicomponents.globalnav.propertytypes.PropertyTypesCarouselHeader (PropertyTypesCarousel.kt:142)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), "PTHeadingText");
            um0 um0Var = um0.f202304k;
            C62931l.m195906b(modifierM15206a, new EgdsHeading(title, um0Var), null, um0Var, 0, interfaceC3048aMo12172C, 3072, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d72.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21327m.m62685v(title, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m62685v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62684u(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
