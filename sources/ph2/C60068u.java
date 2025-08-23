package ph2;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bh2.C6543a;
import coil.compose.AsyncImagePainter;
import coil.compose.C8501a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import db3.C21585p;
import io.ably.lib.transport.Defaults;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc2.C36490a;
import jq1.AbstractC37801b;
import jq1.C37800a;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import ni2.C55186f;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p396l2.C42759h;
import p469o9.C57178i;
import p509p9.EnumC59712e;
import p509p9.EnumC59715h;
import p556qy.SimilarPropertiesQuery;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import pq1.C60875j;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sy.PropertyReviewsSummary;
import sy.SimilarProperty;
import sy.SimilarPropertyPriceInfo;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78226i;

/* compiled from: LodgingSimilarProperties.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010!\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00102\b\u0010 \u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b!\u0010\u001e\u001a\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&*\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lqy/v$b;", "state", "Lkotlin/Function1;", "Liz2/b;", "", "onClick", "s", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)V", "Lqy/v$e;", "similarPropertiesData", "A", "(Lqy/v$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "title", "x", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lqy/v$c;", "property", "F", "(Lqy/v$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsy/dy;", "propertyPriceInfo", "M", "(Lsy/dy;Landroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "R", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "imageUrl", "imageContentDesc", "K", "Lsy/tn;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "O", "(Lsy/tn;Landroidx/compose/runtime/a;I)V", "", "Lni2/e;", "Z", "(Lqy/v$c;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ph2.u */
/* loaded from: classes19.dex */
public final class C60068u {

    /* compiled from: Carousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph2.u$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC37801b f238809d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f238810e;

        /* renamed from: f */
        public final /* synthetic */ List f238811f;

        /* renamed from: g */
        public final /* synthetic */ Function1 f238812g;

        /* compiled from: Carousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ph2.u$a$a, reason: collision with other inner class name */
        public static final class C90044a implements Function1<InterfaceC2252x, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f238813d;

            /* renamed from: e */
            public final /* synthetic */ float f238814e;

            /* renamed from: f */
            public final /* synthetic */ Function1 f238815f;

            /* compiled from: LazyDsl.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
            /* renamed from: ph2.u$a$a$a, reason: collision with other inner class name */
            public static final class C90045a extends Lambda implements Function1<Integer, Object> {

                /* renamed from: d */
                public final /* synthetic */ Function1 f238816d;

                /* renamed from: e */
                public final /* synthetic */ List f238817e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90045a(Function1 function1, List list) {
                    super(1);
                    this.f238816d = function1;
                    this.f238817e = list;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i14) {
                    return this.f238816d.invoke(this.f238817e.get(i14));
                }
            }

            /* compiled from: LazyDsl.kt */
            @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
            @SourceDebugExtension
            /* renamed from: ph2.u$a$a$b */
            public static final class b extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List f238818d;

                /* renamed from: e */
                public final /* synthetic */ float f238819e;

                /* renamed from: f */
                public final /* synthetic */ Function1 f238820f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(List list, float f14, Function1 function1) {
                    super(4);
                    this.f238818d = list;
                    this.f238819e = f14;
                    this.f238820f = function1;
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                    invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                    int i16;
                    if ((i15 & 6) == 0) {
                        i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                    } else {
                        i16 = i15;
                    }
                    if ((i15 & 48) == 0) {
                        i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                    }
                    if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    Object obj = this.f238818d.get(i14);
                    interfaceC3048a.mo12271u(-2009430543);
                    Modifier modifierM7557A = C2043r1.m7557A(Modifier.INSTANCE, this.f238819e);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7557A);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    interfaceC3048a.mo12271u(-1768725456);
                    C60068u.m187546F((SimilarPropertiesQuery.Property) obj, this.f238820f, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12244l();
                    interfaceC3048a.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            public C90044a(List list, float f14, Function1 function1) {
                this.f238813d = list;
                this.f238814e = f14;
                this.f238815f = function1;
            }

            /* renamed from: a */
            public final void m187594a(InterfaceC2252x LazyRow) {
                Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
                List list = this.f238813d;
                float f14 = this.f238814e;
                LazyRow.mo7967j(list.size(), null, new C90045a(C37800a.f145219d, list), C76975c.m241306c(-632812321, true, new b(list, f14, this.f238815f)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
                m187594a(interfaceC2252x);
                return Unit.f159932a;
            }
        }

        public a(AbstractC37801b abstractC37801b, Modifier modifier, List list, Function1 function1) {
            this.f238809d = abstractC37801b;
            this.f238810e = modifier;
            this.f238811f = list;
            this.f238812g = function1;
        }

        /* renamed from: a */
        public final void m187593a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(219922153, i15, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.Carousel.<anonymous> (Carousel.kt:67)");
            }
            float fMo7530f = BoxWithConstraints.mo7530f();
            int numberOfVisibleCards = this.f238809d.getNumberOfVisibleCards() + 2;
            interfaceC3048a.mo12271u(-798235575);
            float fM223050a = this.f238809d.getWithPeak() ? C71327f.m223050a(this.f238809d.getPeakWidthId(), interfaceC3048a, 0) : 0.0f;
            interfaceC3048a.mo12262r();
            float fM223050a2 = C71327f.m223050a(this.f238809d.getCardSpacingId(), interfaceC3048a, 0);
            C2080b.m7740b(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(C2043r1.m7561E(this.f238810e, null, false, 3, null), 0.0f, 1, null), fM223050a2, 0.0f, fM223050a2, 0.0f, 10, null), "carousel_test_tag"), null, null, false, C2008g.f10113a.m7434o(fM223050a2), null, null, false, new C90044a(this.f238811f, C42759h.m134762p((fMo7530f - ((numberOfVisibleCards * fM223050a2) + fM223050a)) / this.f238809d.getNumberOfVisibleCards()), this.f238812g), interfaceC3048a, 0, 238);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m187593a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingSimilarProperties.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ph2.u$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SimilarPropertiesQuery.Property f238821d;

        /* compiled from: LodgingSimilarProperties.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ph2.u$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SimilarPropertiesQuery.Property f238822d;

            public a(SimilarPropertiesQuery.Property property) {
                this.f238822d = property;
            }

            /* renamed from: a */
            public final void m187596a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(509084363, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyCard.<anonymous>.<anonymous>.<anonymous> (LodgingSimilarProperties.kt:219)");
                }
                Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__0x__half, interfaceC3048a, 0));
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048a, 0));
                SimilarPropertiesQuery.Property property = this.f238822d;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                SimilarProperty similarProperty = property.getSimilarProperty();
                C55212s.m171804m(C60068u.m187566Z(property), null, null, interfaceC3048a, 0, 6);
                C60068u.m187558R(similarProperty.getTitle().getText(), similarProperty.getTitle().getLabel(), interfaceC3048a, 0);
                SimilarProperty.Reviews reviews = similarProperty.getReviews();
                C60068u.m187555O(reviews != null ? reviews.getPropertyReviewsSummary() : null, interfaceC3048a, 0);
                List<SimilarProperty.Item> listM221524d = similarProperty.m221524d();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM221524d, 10));
                Iterator<T> it = listM221524d.iterator();
                while (it.hasNext()) {
                    arrayList.add(C55186f.m171760d(((SimilarProperty.Item) it.next()).getLodgingEnrichedMessage(), null, null, 0, null, 15, null));
                }
                C55212s.m171804m(arrayList, null, null, interfaceC3048a, 0, 6);
                SimilarProperty.Price price = similarProperty.getPrice();
                C60068u.m187553M(price != null ? price.getSimilarPropertyPriceInfo() : null, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m187596a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(SimilarPropertiesQuery.Property property) {
            this.f238821d = property;
        }

        /* renamed from: a */
        public final void m187595a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-116382317, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyCard.<anonymous> (LodgingSimilarProperties.kt:205)");
            }
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C71327f.m223050a(C18515R.dimen.sizing__one_hundred_twelve, interfaceC3048a, 0));
            SimilarPropertiesQuery.Property property = this.f238821d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7574i);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            SimilarProperty.Image image = property.getSimilarProperty().getImage();
            SimilarProperty.Image1 image2 = image != null ? image.getImage() : null;
            C60068u.m187551K(image2 != null ? image2.getUrl() : null, image2 != null ? image2.getDescription() : null, interfaceC3048a, 0);
            C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(509084363, true, new a(property), interfaceC3048a, 54), 2, null), null, interfaceC3048a, EGDSCardContent.f272734d, 2);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m187595a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingSimilarProperties.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ph2.u$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f238823d;

        /* renamed from: e */
        public final /* synthetic */ String f238824e;

        public c(String str, String str2) {
            this.f238823d = str;
            this.f238824e = str2;
        }

        /* renamed from: a */
        public final void m187597a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(682885430, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyImage.<anonymous> (LodgingSimilarProperties.kt:324)");
            }
            C57178i.a aVar = new C57178i.a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            String str = this.f238823d;
            if (str == null) {
                str = "";
            }
            C57178i.a aVarM178255d = aVar.m178255d(str);
            aVarM178255d.m178264m(C18515R.drawable.image__missing__fill);
            aVarM178255d.m178260i(C18515R.drawable.image__missing__fill);
            aVarM178255d.m178273v(EnumC59715h.FILL);
            aVarM178255d.m178267p(EnumC59712e.EXACT);
            aVarM178255d.m178254c(false);
            C57178i c57178iM178252a = aVarM178255d.m178252a();
            InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048a.mo12231e(C21585p.m63429j());
            interfaceC3048a.mo12271u(142042721);
            if (interfaceC29139eM86713a == null) {
                interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            }
            interfaceC3048a.mo12262r();
            AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(c57178iM178252a, interfaceC29139eM86713a, null, null, null, 0, interfaceC3048a, 0, 60);
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3323l interfaceC3323lM14103a = InterfaceC3323l.INSTANCE.m14103a();
            String str2 = this.f238824e;
            ImageKt.m6659a(asyncImagePainterM34558d, str2 != null ? str2 : "", modifierM7571f, null, interfaceC3323lM14103a, 0.0f, null, interfaceC3048a, 24960, 104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m187597a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m187541A(final SimilarPropertiesQuery.SimilarProperties similarProperties, @NotNull final Function1<? super InterfaceC35840b, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-82039462);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(similarProperties) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-82039462, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertiesViewContainer (LodgingSimilarProperties.kt:128)");
            }
            if (similarProperties == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C60068u.m187544D(similarProperties, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (similarProperties.m197449b().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ph2.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C60068u.m187545E(similarProperties, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(-1906865868);
                fM48461s5 = C6543a.m28548a(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1906815555);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(C1998d1.m7350m(companion, fM48461s5, 0.0f, 2, null), "similarProperties"), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7560D(modifierM7573h, companion2.m12806i(), true), C71323b.m223039a(C18515R.color.view__secondary__background_color, interfaceC3048aMo12172C, 0), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(215598497);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ph2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60068u.m187542B(interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM6778d, "PropertyDetailsSimilarProperties", false, false, (Function0) objMo12199O, 6, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245677h);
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
            C2024l c2024l = C2024l.f10204a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m187590x(similarProperties.getHeader(), interfaceC3048aMo12172C, 0);
            List<SimilarPropertiesQuery.Property> listM197449b = similarProperties.m197449b();
            AbstractC37801b.a aVar = new AbstractC37801b.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp, false, 0, 0, 28, null);
            interfaceC3048aMo12172C.mo12271u(-874309889);
            C2027m.m7517a(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, C76975c.m241308e(219922153, true, new a(aVar, C2043r1.m7570e(companion, 1.0f), listM197449b, onClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3078, 6);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ph2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187543C(similarProperties, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m187542B(InterfaceC74590v interfaceC74590v) {
        C60071x c60071x = C60071x.f238847a;
        InterfaceC74590v.a.m234672f(interfaceC74590v, c60071x.m187602a().m122970e(), c60071x.m187602a().m122971f(), null, C41076s.m123584f(c60071x.m187603b()), 4, null);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m187543C(SimilarPropertiesQuery.SimilarProperties similarProperties, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187541A(similarProperties, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m187544D(SimilarPropertiesQuery.SimilarProperties similarProperties, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187541A(similarProperties, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m187545E(SimilarPropertiesQuery.SimilarProperties similarProperties, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187541A(similarProperties, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m187546F(final SimilarPropertiesQuery.Property property, final Function1<? super InterfaceC35840b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-785399757);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(property) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-785399757, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyCard (LodgingSimilarProperties.kt:195)");
            }
            if (property == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.r
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C60068u.m187547G(property, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (function1 == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ph2.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C60068u.m187548H(property, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-116382317, true, new b(property), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null);
            interfaceC3048aMo12172C.mo12271u(-1543352246);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(property) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ph2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60068u.m187549I(function1, property);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, null, (Function0) objMo12199O, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ph2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187550J(property, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m187547G(SimilarPropertiesQuery.Property property, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187546F(property, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m187548H(SimilarPropertiesQuery.Property property, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187546F(property, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m187549I(Function1 function1, SimilarPropertiesQuery.Property property) {
        function1.invoke(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(property.getSimilarProperty().getAction().getLinkUrl()), null, 2, null));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m187550J(SimilarPropertiesQuery.Property property, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187546F(property, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m187551K(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1071349272);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1071349272, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyImage (LodgingSimilarProperties.kt:315)");
            }
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(682885430, true, new c(str, str2), interfaceC3048aMo12172C, 54), 2, null), C2043r1.m7574i(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "Property image"), 0.0f, 1, null), C71327f.m223050a(C18515R.dimen.sizing__eighteen, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, EGDSCardContent.f272734d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187552L(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m187552L(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187551K(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m187553M(final SimilarPropertyPriceInfo similarPropertyPriceInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SimilarPropertyPriceInfo.Option option;
        SimilarPropertyPriceInfo.DisplayPrice displayPrice;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(739608691);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(similarPropertyPriceInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(739608691, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyPrice (LodgingSimilarProperties.kt:253)");
            }
            if (similarPropertyPriceInfo != null) {
                Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7420a(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
                List<SimilarPropertyPriceInfo.Option> listM219676a = similarPropertyPriceInfo.getPrice().m219676a();
                String formatted = (listM219676a == null || (option = (SimilarPropertyPriceInfo.Option) CollectionsKt.firstOrNull(listM219676a)) == null || (displayPrice = option.getDisplayPrice()) == null) ? null : displayPrice.getFormatted();
                if (formatted == null) {
                    formatted = "";
                }
                String str = formatted;
                interfaceC3048aMo12172C.mo12271u(87335953);
                if (str.length() > 0) {
                    EnumC52076d enumC52076d = EnumC52076d.f208150g;
                    C18465v0.m46468a(str, new AbstractC52073a.f(enumC52076d, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 60);
                    SimilarPropertyPriceInfo.Qualifier qualifier = similarPropertyPriceInfo.getQualifier();
                    String value = qualifier != null ? qualifier.getValue() : null;
                    interfaceC3048aMo12172C.mo12271u(87347599);
                    if (value != null && value.length() != 0) {
                        C18465v0.m46468a(value, new AbstractC52073a.a(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    SimilarPropertyPriceInfo.SubText subText = similarPropertyPriceInfo.getSubText();
                    String text = subText != null ? subText.getText() : null;
                    if (text != null && text.length() != 0) {
                        C18465v0.m46468a(text, new AbstractC52073a.a(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187554N(similarPropertyPriceInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m187554N(SimilarPropertyPriceInfo similarPropertyPriceInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187553M(similarPropertyPriceInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m187555O(final PropertyReviewsSummary propertyReviewsSummary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-841697142);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(propertyReviewsSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-841697142, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyReviews (LodgingSimilarProperties.kt:348)");
            }
            String localizedScore = propertyReviewsSummary != null ? propertyReviewsSummary.getLocalizedScore() : null;
            if (localizedScore != null) {
                C81400d.a aVar = new C81400d.a(0, 1, null);
                int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, EnumC52076d.f208150g.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    aVar.m257448g(localizedScore + " ");
                    Unit unit = Unit.f159932a;
                    aVar.m257453l(iM257456o);
                    String localizedTotal = propertyReviewsSummary.getLocalizedTotal();
                    if (localizedTotal != null) {
                        aVar.m257448g(localizedTotal);
                    }
                    int i16 = i15;
                    C81400d c81400dM257458q = aVar.m257458q();
                    AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 5, null);
                    interfaceC3048aMo12172C.mo12271u(1493596445);
                    boolean z14 = (i16 & 14) == 4;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ph2.j
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C60068u.m187556P(propertyReviewsSummary, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46469b(c81400dM257458q, bVar, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                } catch (Throwable th4) {
                    aVar.m257453l(iM257456o);
                    throw th4;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187557Q(propertyReviewsSummary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m187556P(PropertyReviewsSummary propertyReviewsSummary, InterfaceC77038w clearAndSetSemantics) {
        String localizedScore;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        PropertyReviewsSummary.LocalizedSubtitleA11y localizedSubtitleA11y = propertyReviewsSummary.getLocalizedSubtitleA11y();
        if (localizedSubtitleA11y == null || (localizedScore = localizedSubtitleA11y.getAccessibilityLabel()) == null) {
            localizedScore = propertyReviewsSummary.getLocalizedScore();
        }
        C77035t.m241632d0(clearAndSetSemantics, localizedScore);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m187557Q(PropertyReviewsSummary propertyReviewsSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187555O(propertyReviewsSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m187558R(String str, String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        final String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1732891243);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            str4 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1732891243, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertyTitle (LodgingSimilarProperties.kt:294)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(821442097);
            if (str != null && str.length() != 0) {
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            }
            str3 = str;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(821451196);
            if (str2 == null || str2.length() == 0) {
                str4 = str2;
            } else {
                str4 = str2;
                C18465v0.m46468a(str4, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.b.f208126f << 3), 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187559S(str3, str4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m187559S(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187558R(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final List<LodgingEnrichedMessageData> m187566Z(SimilarPropertiesQuery.Property property) {
        Mark mark;
        Icon icon;
        List<SimilarProperty.FeaturedMessage> listM221522b = property.getSimilarProperty().m221522b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM221522b, 10));
        for (SimilarProperty.FeaturedMessage featuredMessage : listM221522b) {
            String text = featuredMessage.getText();
            List listM123527n = C41063f.m123527n();
            SimilarProperty.OnIcon onIcon = featuredMessage.getGraphic().getOnIcon();
            C62970o c62970oM196001l = null;
            C62959d c62959dM195969j = (onIcon == null || (icon = onIcon.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
            String accessibility = featuredMessage.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            SimilarProperty.OnMark onMark = featuredMessage.getGraphic().getOnMark();
            if (onMark != null && (mark = onMark.getMark()) != null) {
                c62970oM196001l = C62974s.m196001l(mark, null, 1, null);
            }
            arrayList.add(new LodgingEnrichedMessageData(text, listM123527n, c62959dM195969j, accessibility, null, c62970oM196001l, new AbstractC52073a.b(null, null, 0, null, 15, null)));
        }
        return arrayList;
    }

    /* renamed from: s */
    public static final void m187585s(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SimilarPropertiesQuery.Data>> state, final Function1<? super InterfaceC35840b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        SimilarPropertiesQuery.PropertyInfo propertyInfo;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1695441521);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(699567431);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ph2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C60068u.m187586t((InterfaceC35840b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1695441521, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.LodgingSimilarProperties (LodgingSimilarProperties.kt:79)");
            }
            AbstractC76863d<SimilarPropertiesQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(699569569);
                SimilarPropertiesQuery.Data dataMo240752a = state.getValue().mo240752a();
                m187541A((dataMo240752a == null || (propertyInfo = dataMo240752a.getPropertyInfo()) == null) ? null : propertyInfo.getSimilarProperties(), function1, interfaceC3048aMo12172C, i16 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(699574470);
                m187588v(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(699568061);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(212033658);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187587u(state, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m187586t(InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m187587u(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187585s(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m187588v(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1272082457);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1272082457, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.LodgingSimilarPropertiesLoading (LodgingSimilarProperties.kt:91)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null), C18516a.f60310a.m47731lp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifierM6778d, c18518c.m48120B5(interfaceC3048aMo12172C, i15)), "SimilarPropertiesLoading");
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i15));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048a2, 384, 123);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048a2, i15)), companion2.m12809l(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(-26026238);
            for (int i16 = 0; i16 < 2; i16++) {
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C60048a.f238760a.m187536a(), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), null, null, interfaceC3048a2, EGDSCardAttributes.f272704i, 6);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187589w(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m187589w(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187588v(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m187590x(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(854277532);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(854277532, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.similarproperties.SimilarPropertiesTitle (LodgingSimilarProperties.kt:177)");
            }
            if (str == null || str.length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph2.e
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C60068u.m187591y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C18465v0.m46468a(str, new AbstractC52073a.f(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), C1998d1.m7350m(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 0.0f, 2, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.f.f208130f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ph2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60068u.m187592z(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m187591y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187590x(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m187592z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187590x(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
