package m02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b02.C5833p;
import b02.CollectionTabCarouselUIConfiguration;
import c02.C7300a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsSpannableText;
import j02.C35901p;
import java.util.List;
import jo.DiscoveryHeading;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45767i2;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p189du.CollectionHeroTile;
import p189du.CollectionResultSummary;
import p189du.CollectionTileContent;
import p189du.TermsAndConditionsDialog;
import uz2.AbstractC76863d;

/* compiled from: DiscoveryTabbedModule.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0097\u0005\u0010-\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u001f\u0010\r\u001a\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n¢\u0006\u0002\b\f2'\u0010\u0012\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00110\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00160\n2-\u0010\u001a\u001a)\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00110\n2B\u0010\u001e\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00110\u001b2f\u0010#\u001ab\u0012\u0013\u0012\u00118\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00030\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010%\u001a\u00020$2>\u0010'\u001a:\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0006\u0012\u0004\u0018\u00010&0\u001b2<\u0010(\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00140\u001b28\u0010*\u001a4\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0006\u0012\u0004\u0018\u00010)0\u001b26\u0010,\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00140\u001bH\u0001¢\u0006\u0004\b-\u0010.\u001a\u0083\u0004\u00102\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00028\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00112\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\b\u00100\u001a\u0004\u0018\u00010\u001626\u0010,\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u00140\u001b2B\u0010\u001e\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00110\u001b28\u0010*\u001a4\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0006\u0012\u0004\u0018\u00010)0\u001b2>\u0010'\u001a:\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0006\u0012\u0004\u0018\u00010&0\u001b2\u0006\u0010%\u001a\u00020$2f\u0010#\u001ab\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00140\u001f2<\u0010(\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00140\u001bH\u0003¢\u0006\u0004\b2\u00103\u001a'\u00108\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u00162\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0006H\u0003¢\u0006\u0004\b8\u00109¨\u0006:²\u0006\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Result", "Data", "TabInfo", "Item", "Landroidx/compose/ui/Modifier;", "modifier", "", "componentName", "Luz2/d;", "result", "Lkotlin/Function1;", "Luz2/d$c;", "Lkotlin/ExtensionFunctionType;", "unwrapResult", "Lkotlin/ParameterName;", "name", "data", "", "getTabAndContentHolderList", "Lkotlin/Function0;", "", "contentOnLoading", "Lm02/d2;", "getHeading", "contentHolders", "Ldu/x0;", "getTabs", "Lkotlin/Function2;", "", "tabIndex", "getCarouselItems", "Lkotlin/Function4;", "cardContent", "carouselIndex", "carouselItems", "getCarouselContent", "Lb02/g;", "uiConfiguration", "Ldu/c$a;", "getCtaButton", "onCTAButtonClick", "Ldu/b;", "getTermsAndConditionsDialog", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onSelectedTab", "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Luz2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function6;Lb02/g;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "tabs", "header", "item", "h", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Object;Ljava/util/List;Ljava/util/List;Lm02/d2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lb02/g;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "heading", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "singleItemsGroupIdentifier", PhoneLaunchActivity.TAG, "(Lm02/d2;FLjava/lang/String;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.i2 */
/* loaded from: classes19.dex */
public final class C45767i2 {

    /* JADX INFO: Add missing generic type declarations: [Data] */
    /* compiled from: DiscoveryTabbedModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m02.i2$a */
    public static final class a<Data> implements Function3<Data, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Data, List<TabInfo>> f183785d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Data, DiscoveryTabbedModuleHeading> f183786e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<? extends TabInfo>, List<CollectionTileContent>> f183787f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f183788g;

        /* renamed from: h */
        public final /* synthetic */ String f183789h;

        /* renamed from: i */
        public final /* synthetic */ Function2<Data, Integer, Unit> f183790i;

        /* renamed from: j */
        public final /* synthetic */ Function2<List<? extends TabInfo>, Integer, List<Item>> f183791j;

        /* renamed from: k */
        public final /* synthetic */ Function2<Data, Integer, TermsAndConditionsDialog> f183792k;

        /* renamed from: l */
        public final /* synthetic */ Function2<List<? extends TabInfo>, Integer, CollectionHeroTile.CarouselCTAButton> f183793l;

        /* renamed from: m */
        public final /* synthetic */ CollectionTabCarouselUIConfiguration f183794m;

        /* renamed from: n */
        public final /* synthetic */ Function6<Item, Integer, Integer, List<? extends Item>, InterfaceC3048a, Integer, Unit> f183795n;

        /* renamed from: o */
        public final /* synthetic */ Function2<List<? extends TabInfo>, Integer, Unit> f183796o;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Data, ? extends List<? extends TabInfo>> function1, Function1<? super Data, DiscoveryTabbedModuleHeading> function12, Function1<? super List<? extends TabInfo>, ? extends List<CollectionTileContent>> function13, Modifier modifier, String str, Function2<? super Data, ? super Integer, Unit> function2, Function2<? super List<? extends TabInfo>, ? super Integer, ? extends List<? extends Item>> function22, Function2<? super Data, ? super Integer, TermsAndConditionsDialog> function23, Function2<? super List<? extends TabInfo>, ? super Integer, CollectionHeroTile.CarouselCTAButton> function24, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function6<? super Item, ? super Integer, ? super Integer, ? super List<? extends Item>, ? super InterfaceC3048a, ? super Integer, Unit> function6, Function2<? super List<? extends TabInfo>, ? super Integer, Unit> function25) {
            this.f183785d = function1;
            this.f183786e = function12;
            this.f183787f = function13;
            this.f183788g = modifier;
            this.f183789h = str;
            this.f183790i = function2;
            this.f183791j = function22;
            this.f183792k = function23;
            this.f183793l = function24;
            this.f183794m = collectionTabCarouselUIConfiguration;
            this.f183795n = function6;
            this.f183796o = function25;
        }

        /* renamed from: h */
        public static final List m144174h(Function1 function1, Object obj) {
            return (List) function1.invoke(obj);
        }

        /* renamed from: i */
        public static final <TabInfo> List<TabInfo> m144175i(InterfaceC53426d3<? extends List<? extends TabInfo>> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* renamed from: g */
        public final void m144176g(final Data data, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(data) : interfaceC3048a.mo12203Q(data) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-687807014, i15, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryTabbedModule.<anonymous> (DiscoveryTabbedModule.kt:63)");
            }
            interfaceC3048a.mo12271u(1491211616);
            int i16 = i15 & 14;
            boolean z14 = true;
            boolean zMo12268t = (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048a.mo12268t(data))) | interfaceC3048a.mo12268t(this.f183785d);
            final Function1<Data, List<TabInfo>> function1 = this.f183785d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: m02.h2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45767i2.a.m144174h(function1, data);
                    }
                });
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1491216433);
            if (i16 != 4 && ((i15 & 8) == 0 || !interfaceC3048a.mo12268t(data))) {
                z14 = false;
            }
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f183786e) | z14;
            Function1<Data, DiscoveryTabbedModuleHeading> function12 = this.f183786e;
            DiscoveryTabbedModuleHeading discoveryTabbedModuleHeadingMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t2 || discoveryTabbedModuleHeadingMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                discoveryTabbedModuleHeadingMo12199O = function12.invoke(data);
                interfaceC3048a.mo12187I(discoveryTabbedModuleHeadingMo12199O);
            }
            DiscoveryTabbedModuleHeading discoveryTabbedModuleHeading = (DiscoveryTabbedModuleHeading) discoveryTabbedModuleHeadingMo12199O;
            interfaceC3048a.mo12262r();
            List listM144175i = m144175i(interfaceC53426d3);
            interfaceC3048a.mo12271u(1491218719);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(listM144175i) | interfaceC3048a.mo12268t(this.f183787f);
            Function1<List<? extends TabInfo>, List<CollectionTileContent>> function13 = this.f183787f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = (List) function13.invoke(m144175i(interfaceC53426d3));
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            List list = (List) objMo12199O2;
            interfaceC3048a.mo12262r();
            if (!list.isEmpty()) {
                C45767i2.m144170h(this.f183788g, this.f183789h, data, m144175i(interfaceC53426d3), list, discoveryTabbedModuleHeading, this.f183790i, this.f183791j, this.f183792k, this.f183793l, this.f183794m, this.f183795n, this.f183796o, interfaceC3048a, (i15 << 6) & 896, AbstractC53901a.f216053a);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, InterfaceC3048a interfaceC3048a, Integer num) {
            m144176g(obj, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <Result, Data, TabInfo, Item> void m144166d(androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<? extends Result> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super uz2.AbstractC76863d.Success<? extends Result>, ? extends Data> r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super Data, ? extends java.util.List<? extends TabInfo>> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super Data, m02.DiscoveryTabbedModuleHeading> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends TabInfo>, ? extends java.util.List<p189du.CollectionTileContent>> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.util.List<? extends TabInfo>, ? super java.lang.Integer, ? extends java.util.List<? extends Item>> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function6<? super Item, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.util.List<? extends Item>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final b02.CollectionTabCarouselUIConfiguration r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.util.List<? extends TabInfo>, ? super java.lang.Integer, p189du.CollectionHeroTile.CarouselCTAButton> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.util.List<? extends TabInfo>, ? super java.lang.Integer, kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super Data, ? super java.lang.Integer, p189du.TermsAndConditionsDialog> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super Data, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45767i2.m144166d(androidx.compose.ui.Modifier, java.lang.String, uz2.d, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function6, b02.g, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m144167e(Modifier modifier, String str, AbstractC76863d abstractC76863d, Function1 function1, Function1 function12, Function2 function2, Function1 function13, Function1 function14, Function2 function22, Function6 function6, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function2 function23, Function2 function24, Function2 function25, Function2 function26, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m144166d(modifier, str, abstractC76863d, function1, function12, function2, function13, function14, function22, function6, collectionTabCarouselUIConfiguration, function23, function24, function25, function26, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m144168f(final DiscoveryTabbedModuleHeading discoveryTabbedModuleHeading, final float f14, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsSpannableText egdsSpannableText;
        Modifier.Companion companion;
        CollectionResultSummary.DealsDate dealsDate;
        EgdsSpannableText egdsSpannableText2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1177557067);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(discoveryTabbedModuleHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1177557067, i15, -1, "com.eg.shareduicomponents.discovery.modules.Header (DiscoveryTabbedModule.kt:142)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(companion2, f14, 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            DiscoveryHeading discoveryHeading = discoveryTabbedModuleHeading.getDiscoveryHeading();
            interfaceC3048aMo12172C.mo12271u(406700972);
            if (discoveryHeading == null) {
                companion = companion2;
                egdsSpannableText = null;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                float fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
                AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                AbstractC52073a.c cVar2 = new AbstractC52073a.c(null, null, 0, null, 15, null);
                int i17 = ((i15 >> 3) & 112) | 1572864 | (AbstractC52073a.e.f208129f << 9);
                int i18 = AbstractC52073a.c.f208127f;
                egdsSpannableText = null;
                C35901p.m107281h(discoveryHeading, str, null, eVar, cVar, cVar2, true, null, fM48461s5, 0.0f, Integer.MAX_VALUE, interfaceC3048aMo12172C, i17 | (i18 << 12) | (i18 << 15), 6, 644);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                companion = companion2;
                C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 7, null), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            CollectionResultSummary summary = discoveryTabbedModuleHeading.getSummary();
            EgdsSpannableText egdsSpannableTextM30769a = (summary == null || (dealsDate = summary.getDealsDate()) == null || (egdsSpannableText2 = dealsDate.getEgdsSpannableText()) == null) ? egdsSpannableText : C7300a.m30769a(egdsSpannableText2);
            interfaceC3048aMo12172C.mo12271u(406724473);
            if (egdsSpannableTextM30769a != null) {
                C9098x.m35887w(egdsSpannableTextM30769a, C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, null, null, null, null, interfaceC3048aMo12172C, 0, 124);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45767i2.m144169g(discoveryTabbedModuleHeading, f14, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m144169g(DiscoveryTabbedModuleHeading discoveryTabbedModuleHeading, float f14, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144168f(discoveryTabbedModuleHeading, f14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final <Data, TabInfo, Item> void m144170h(final Modifier modifier, final String str, final Data data, final List<? extends TabInfo> list, final List<CollectionTileContent> list2, final DiscoveryTabbedModuleHeading discoveryTabbedModuleHeading, final Function2<? super Data, ? super Integer, Unit> function2, final Function2<? super List<? extends TabInfo>, ? super Integer, ? extends List<? extends Item>> function22, final Function2<? super Data, ? super Integer, TermsAndConditionsDialog> function23, final Function2<? super List<? extends TabInfo>, ? super Integer, CollectionHeroTile.CarouselCTAButton> function24, final CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, final Function6<? super Item, ? super Integer, ? super Integer, ? super List<? extends Item>, ? super InterfaceC3048a, ? super Integer, Unit> function6, final Function2<? super List<? extends TabInfo>, ? super Integer, Unit> function25, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        List<? extends TabInfo> list3;
        List<CollectionTileContent> list4;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-629599527);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            list3 = list;
            i16 |= interfaceC3048aMo12172C.mo12203Q(list3) ? 2048 : 1024;
        } else {
            list3 = list;
        }
        if ((i14 & 24576) == 0) {
            list4 = list2;
            i16 |= interfaceC3048aMo12172C.mo12203Q(list4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            list4 = list2;
        }
        if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(discoveryTabbedModuleHeading) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function23) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function24) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(collectionTabCarouselUIConfiguration) : interfaceC3048aMo12172C.mo12203Q(collectionTabCarouselUIConfiguration) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function6) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function25) ? 256 : 128;
        }
        int i18 = i17;
        if ((i16 & 306783379) == 306783378 && (i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-629599527, i16, i18, "com.eg.shareduicomponents.discovery.modules.SuccessContent (DiscoveryTabbedModule.kt:110)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "Discovery Module - Tabbed Collection content");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            int i19 = i16;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1167764613);
            if (discoveryTabbedModuleHeading != null) {
                m144168f(discoveryTabbedModuleHeading, collectionTabCarouselUIConfiguration.getNonCarouselHorizontalPadding(), str + " 0", interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i24 = i19 >> 9;
            int i25 = ((i19 >> 6) & 1022) | (i24 & 7168) | (57344 & i24) | (458752 & i24) | (i24 & 3670016) | (AbstractC53901a.f216053a << 21);
            int i26 = i18 << 21;
            C5833p.m26353n(data, list3, list4, function2, function22, function23, function24, collectionTabCarouselUIConfiguration, function6, function25, interfaceC3048aMo12172C, i25 | (29360128 & i26) | (234881024 & i26) | (i26 & 1879048192));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45767i2.m144171i(modifier, str, data, list, list2, discoveryTabbedModuleHeading, function2, function22, function23, function24, collectionTabCarouselUIConfiguration, function6, function25, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m144171i(Modifier modifier, String str, Object obj, List list, List list2, DiscoveryTabbedModuleHeading discoveryTabbedModuleHeading, Function2 function2, Function2 function22, Function2 function23, Function2 function24, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function6 function6, Function2 function25, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144170h(modifier, str, obj, list, list2, discoveryTabbedModuleHeading, function2, function22, function23, function24, collectionTabCarouselUIConfiguration, function6, function25, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }
}
