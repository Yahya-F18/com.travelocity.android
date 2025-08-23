package m02;

import a02.C0046c0;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import java.util.List;
import jo.DiscoveryItemsGroup;
import k02.C38580k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import r02.C63526g;
import uz2.AbstractC76863d;
import uz2.EGError;
import zz2.C89025f;

/* compiled from: ListCollectionDiscoveryModule.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aj\u0010\u0011\u001a\u00020\r*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u0011\u0010\u0012\u001aZ\u0010\u0015\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aL\u0010\u001a\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Luz2/d;", "Lfo/b$r;", "result", "", "componentName", "Lm02/n2;", "style", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "success", "", "onLoaded", "Lc02/s;", "interaction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/lazy/x;Luz2/d;Ljava/lang/String;Lm02/n2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lfo/b$m;", "data", "g", "(Landroidx/compose/foundation/lazy/x;Lfo/b$m;Lm02/n2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/lazy/x;Lm02/n2;)V", "Luz2/d$a;", "b", "(Landroidx/compose/foundation/lazy/x;Ljava/lang/String;Luz2/d$a;Lkotlin/jvm/functions/Function1;)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m02.m2 */
/* loaded from: classes19.dex */
public final class C45783m2 {

    /* compiled from: ListCollectionDiscoveryModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.m2$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f183847d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d.Error<CollectionLodgingCarouselComponentLoadQuery.Data> f183848e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f183849f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, AbstractC76863d.Error<CollectionLodgingCarouselComponentLoadQuery.Data> error, Function1<? super Boolean, Unit> function1) {
            this.f183847d = str;
            this.f183848e = error;
            this.f183849f = function1;
        }

        /* renamed from: a */
        public final void m144258a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            String string;
            EGError eGError;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1834781556, i14, -1, "com.eg.shareduicomponents.discovery.modules.error.<anonymous> (ListCollectionDiscoveryModule.kt:89)");
            }
            String str = this.f183847d;
            List<EGError> listM240754c = this.f183848e.m240754c();
            if (listM240754c == null || (eGError = (EGError) CollectionsKt.firstOrNull(listM240754c)) == null || (string = eGError.getMessage()) == null) {
                string = this.f183848e.getThrowable().toString();
            }
            C89025f.m279683f(str, string, null, null, interfaceC3048a, 0, 12);
            this.f183849f.invoke(Boolean.FALSE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m144258a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ListCollectionDiscoveryModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.m2$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ListCollectionDiscoveryStyle f183850d;

        public b(ListCollectionDiscoveryStyle listCollectionDiscoveryStyle) {
            this.f183850d = listCollectionDiscoveryStyle;
        }

        /* renamed from: a */
        public final void m144259a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(152647901, i14, -1, "com.eg.shareduicomponents.discovery.modules.loading.<anonymous> (ListCollectionDiscoveryModule.kt:75)");
            }
            nh0 contentSize = this.f183850d.getCardsProperties().getContentSize();
            C42759h cardsVerticalArrangement = this.f183850d.getCardsVerticalArrangement();
            interfaceC3048a.mo12271u(-1287871124);
            float fM48144E5 = cardsVerticalArrangement == null ? C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b) : cardsVerticalArrangement.m134769v();
            interfaceC3048a.mo12262r();
            C42759h horizontalPadding = this.f183850d.getModuleProperties().getHorizontalPadding();
            interfaceC3048a.mo12271u(-1287868298);
            float fM48461s5 = horizontalPadding == null ? C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b) : horizontalPadding.m134769v();
            interfaceC3048a.mo12262r();
            C0046c0.m118b(contentSize, fM48144E5, fM48461s5, 0, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m144259a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m144252b(InterfaceC2252x interfaceC2252x, String str, AbstractC76863d.Error<CollectionLodgingCarouselComponentLoadQuery.Data> error, Function1<? super Boolean, Unit> function1) {
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1834781556, true, new a(str, error, function1)), 3, null);
    }

    /* renamed from: c */
    public static final void m144253c(@NotNull InterfaceC2252x interfaceC2252x, @NotNull AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> result, @NotNull String componentName, @NotNull ListCollectionDiscoveryStyle style, @NotNull Function1<? super Boolean, Unit> onLoaded, @NotNull Function1<? super AbstractC7318s, Unit> interaction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(onLoaded, "onLoaded");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (result instanceof AbstractC76863d.Success) {
            m144257g(interfaceC2252x, ((CollectionLodgingCarouselComponentLoadQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getCollectionLodgingCarousel(), style, interaction, onLoaded);
        } else if (result instanceof AbstractC76863d.Loading) {
            m144256f(interfaceC2252x, style);
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            m144252b(interfaceC2252x, componentName, (AbstractC76863d.Error) result, onLoaded);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m144254d(InterfaceC2252x interfaceC2252x, AbstractC76863d abstractC76863d, String str, ListCollectionDiscoveryStyle listCollectionDiscoveryStyle, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "CollectionsModule";
        }
        String str2 = str;
        if ((i14 & 8) != 0) {
            function1 = new Function1() { // from class: m02.l2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C45783m2.m144255e(((Boolean) obj2).booleanValue());
                }
            };
        }
        m144253c(interfaceC2252x, abstractC76863d, str2, listCollectionDiscoveryStyle, function1, function12);
    }

    /* renamed from: e */
    public static final Unit m144255e(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m144256f(InterfaceC2252x interfaceC2252x, ListCollectionDiscoveryStyle listCollectionDiscoveryStyle) {
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(152647901, true, new b(listCollectionDiscoveryStyle)), 3, null);
    }

    /* renamed from: g */
    public static final void m144257g(InterfaceC2252x interfaceC2252x, CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, ListCollectionDiscoveryStyle listCollectionDiscoveryStyle, Function1<? super AbstractC7318s, Unit> function1, Function1<? super Boolean, Unit> function12) {
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody;
        DiscoveryItemsGroup discoveryItemsGroupM197797l = C63526g.m197797l(collectionLodgingCarousel, listCollectionDiscoveryStyle.getKeepPriceOrder());
        if (discoveryItemsGroupM197797l != null) {
            C38580k.m115429b(interfaceC2252x, 0, null, listCollectionDiscoveryStyle, discoveryItemsGroupM197797l, function1, 2, null);
        }
        CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = collectionLodgingCarousel.getCollectionBody();
        List<CollectionLodgingCarouselComponentLoadQuery.Tile> listM82291d = (collectionBody == null || (onCollectionCarouselMediaTilesBody = collectionBody.getOnCollectionCarouselMediaTilesBody()) == null) ? null : onCollectionCarouselMediaTilesBody.m82291d();
        function12.invoke(Boolean.valueOf(!(listM82291d == null || listM82291d.isEmpty())));
    }
}
