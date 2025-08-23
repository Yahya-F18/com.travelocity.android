package in2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import ge.EgdsHeading;
import i00.AndroidProductDetailPageReviewsOverviewComponentQuery;
import in2.AbstractC35023u;
import in2.C34987d1;
import java.util.Iterator;
import java.util.List;
import jn2.C37329a;
import k00.EgdsInlineLinkFragment;
import k00.PopUpMessageFragment;
import k00.ProductSupportingMessageFragment;
import k00.ProductTextInfoSectionFragment;
import k00.ReviewCategoryFragment;
import kb3.EnumC39133a;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.um0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import nr1.C55916b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62919e0;
import qq1.C62931l;
import re.EgdsStylizedTextFragment;
import s72.C68037m;
import s72.C68038n;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sl2.C69229c;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;
import xv3.InterfaceC84103o0;
import yl2.C85702b;

/* compiled from: ProductReviewsOverview.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a=\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a;\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b!\u0010\u0014\u001a1\u0010$\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u0015H\u0001¢\u0006\u0004\b$\u0010%\u001a#\u0010(\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010&H\u0001¢\u0006\u0004\b(\u0010)\u001a7\u0010,\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b,\u0010-\u001aE\u00103\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u00101\u001a\u0002002\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0007¢\u0006\u0004\b3\u00104\u001a5\u00108\u001a\u00020\u00052\u000e\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u0001052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b8\u00109\u001a;\u0010:\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\f\u00107\u001a\b\u0012\u0004\u0012\u000206052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b:\u0010;\u001aF\u0010A\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010=\u001a\u00020<2#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b>\u0012\b\b?\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\bA\u0010B\u001a/\u0010F\u001a\u00020\u00052\u0006\u0010C\u001a\u00020&2\b\u0010D\u001a\u0004\u0018\u00010&2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0003¢\u0006\u0004\bF\u0010G\u001a#\u0010J\u001a\u0004\u0018\u00010&*\b\u0012\u0004\u0012\u00020H052\u0006\u0010I\u001a\u00020&H\u0002¢\u0006\u0004\bJ\u0010K¨\u0006O²\u0006\f\u0010M\u001a\u00020L8\nX\u008a\u0084\u0002²\u0006\u000e\u0010N\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Li00/a$d;", "result", "Lkotlin/Function1;", "Lin2/u;", "", "reviewsOverviewInteraction", "y0", "(Luz2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "data", "x0", "(Landroidx/compose/ui/Modifier;Li00/a$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lk00/w;", "reviewCategoryFragment", "s0", "(Lk00/w;Landroidx/compose/runtime/a;I)V", "Li00/a$o;", "F0", "(Landroidx/compose/ui/Modifier;Li00/a$o;Landroidx/compose/runtime/a;II)V", "", "isNativePLVCFeatureGateEnabled", "isGuestImagesTNLOn", "reviewsOverview", "Lkotlin/Function0;", "onReviewsClicked", "H0", "(Landroidx/compose/ui/Modifier;ZZLi00/a$o;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "f0", "(Li00/a$o;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "i0", "(Li00/a$o;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "n0", "Li00/a$r;", "superlative", "q0", "(Landroidx/compose/ui/Modifier;ZLi00/a$r;ZLandroidx/compose/runtime/a;II)V", "", "secondaryDisclaimer", "l0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Li00/a$n;", "primaryDisclaimer", "X", "(Landroidx/compose/ui/Modifier;Li00/a$n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lk00/i;", "messageFragment", "Landroidx/compose/material/f2;", "state", "onDismiss", "I", "(Lk00/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "Lk00/i$a;", "contentList", "Q", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "T", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lk00/a;", "link", "Lkotlin/ParameterName;", "name", "productReviewsOverviewInteraction", "L", "(Landroidx/compose/ui/Modifier;Lk00/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "guestChoiceBadge", "descriptionText", "reviewsContent", "V", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Li00/a$s;", Element.JSON_PROPERTY_KEY, "L0", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "isExpanded", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: in2.d1 */
/* loaded from: classes2.dex */
public final class C34987d1 {

    /* compiled from: ProductReviewsOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: in2.d1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PopUpMessageFragment f133359d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC35023u, Unit> f133360e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PopUpMessageFragment popUpMessageFragment, Function1<? super AbstractC35023u, Unit> function1) {
            this.f133359d = popUpMessageFragment;
            this.f133360e = function1;
        }

        /* renamed from: a */
        public final void m104646a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-230574350, i14, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductDisclaimerBottomSheet.<anonymous> (ProductReviewsOverview.kt:608)");
            }
            PopUpMessageFragment popUpMessageFragment = this.f133359d;
            if (popUpMessageFragment != null) {
                C34987d1.m104584Q(popUpMessageFragment.m115285a(), this.f133360e, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104646a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: in2.d1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f133361d;

        /* renamed from: e */
        public final /* synthetic */ String f133362e;

        /* renamed from: f */
        public final /* synthetic */ String f133363f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, String str, String str2) {
            this.f133361d = function2;
            this.f133362e = str;
            this.f133363f = str2;
        }

        /* renamed from: a */
        public final void m104647a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1413952895, i14, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewGuestChoiceCard.<anonymous> (ProductReviewsOverview.kt:717)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48128C5(interfaceC3048a, i15)), "GuestChoiceCard");
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f133361d;
            String str = this.f133362e;
            String str2 = this.f133363f;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            function2.invoke(interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316546g, EnumC77608b.f316457k), C3519q2.m15206a(C2043r1.m7563G(c2044s.mo7548c(companion, companion2.m12808k()), null, false, 3, null), "GuestChoiceBadge"), str, new AbstractC79166b.a(C18376R.drawable.icon__trophy, null, null, 6, null), str, interfaceC3048a, AbstractC77610d.Standard.f316509e | (AbstractC79166b.a.f326108e << 9), 0);
            String str3 = !(str2 == null || StringsKt.m130339n0(str2)) ? str2 : null;
            interfaceC3048a.mo12271u(-591858966);
            if (str3 != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a, i15)), interfaceC3048a, 0);
                C18465v0.m46468a(str3, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "GuestChoiceText"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104647a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: in2.d1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer f133364d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC35023u, Unit> f133365e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f133366f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f133367g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer primaryDisclaimer, Function1<? super AbstractC35023u, Unit> function1, C20475j c20475j, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f133364d = primaryDisclaimer;
            this.f133365e = function1;
            this.f133366f = c20475j;
            this.f133367g = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m104649h(C20475j c20475j, InterfaceC53449i1 interfaceC53449i1) {
            C34987d1.m104595a0(interfaceC53449i1, false);
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m104650g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(322568819, i14, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewDisclaimerText.<anonymous>.<anonymous>.<anonymous> (ProductReviewsOverview.kt:572)");
            }
            ProductTextInfoSectionFragment.Message message = this.f133364d.getProductTextInfoSectionFragment().getMessage();
            PopUpMessageFragment popUpMessageFragment = message != null ? message.getPopUpMessageFragment() : null;
            Function1<AbstractC35023u, Unit> function1 = this.f133365e;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14);
            interfaceC3048a.mo12271u(-1709386767);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f133366f);
            final C20475j c20475j = this.f133366f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f133367g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: in2.e1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34987d1.c.m104649h(c20475j, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C34987d1.m104572I(popUpMessageFragment, function1, c2738f2M10779j, (Function0) objMo12199O, interfaceC3048a, C2738f2.f14586e << 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104650g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: in2.d1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview f133368d;

        /* renamed from: e */
        public final /* synthetic */ boolean f133369e;

        /* renamed from: f */
        public final /* synthetic */ boolean f133370f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC35023u, Unit> f133371g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, boolean z14, boolean z15, Function1<? super AbstractC35023u, Unit> function1) {
            this.f133368d = reviewsOverview;
            this.f133369e = z14;
            this.f133370f = z15;
            this.f133371g = function1;
        }

        /* renamed from: a */
        public final void m104651a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1006784471, i14, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewRating.<anonymous>.<anonymous> (ProductReviewsOverview.kt:380)");
            }
            C34987d1.m104611i0(this.f133368d, this.f133369e, this.f133370f, this.f133371g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m104651a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsOverview.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewsOverviewKt$ProductReviewsOverview$4$1$1$1", m123675f = "ProductReviewsOverview.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: in2.d1$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f133372d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f133373e;

        /* renamed from: f */
        public final /* synthetic */ AndroidProductDetailPageReviewsOverviewComponentQuery.Data f133374f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC74590v interfaceC74590v, AndroidProductDetailPageReviewsOverviewComponentQuery.Data data, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f133373e = interfaceC74590v;
            this.f133374f = data;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f133373e, this.f133374f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f133372d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f133373e, C37329a.m111572b(this.f133374f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsOverview.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewsOverviewKt$ProductReviewsOverview$4$2$1", m123675f = "ProductReviewsOverview.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: in2.d1$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f133375d;

        /* renamed from: e */
        public final /* synthetic */ String f133376e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f133377f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, InterfaceC74590v interfaceC74590v, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f133376e = str;
            this.f133377f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f133376e, this.f133377f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f133375d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String str = this.f133376e;
            if (str != null && !StringsKt.m130339n0(str)) {
                InterfaceC74590v.a.m234668b(this.f133377f, C55916b.f221885a.m174478a("Product Details"), null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final Unit m104557A0(InterfaceC74590v interfaceC74590v, AndroidProductDetailPageReviewsOverviewComponentQuery.Data data, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, C37329a.m111575e(data));
        function1.invoke(new AbstractC35023u.ReviewsOverviewShowAllProductReviewsEvent(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m104559B0(Modifier modifier, AndroidProductDetailPageReviewsOverviewComponentQuery.Data data, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m104641x0(modifier, data, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m104561C0(AbstractC76863d abstractC76863d, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104643y0(abstractC76863d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m104563D0(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final float m104565E0(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: F0 */
    public static final void m104567F0(Modifier modifier, final AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(521456094);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(reviewsOverview) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(521456094, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewsOverviewNoReviews (ProductReviewsOverview.kt:285)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7436q(c18518c.m48120B5(interfaceC3048aMo12172C, i18), companion.m12806i()), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            m104621n0(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 7, null), reviewsOverview, interfaceC3048aMo12172C, i16 & 112, 0);
            AndroidProductDetailPageReviewsOverviewComponentQuery.Heading heading = reviewsOverview != null ? reviewsOverview.getHeading() : null;
            interfaceC3048aMo12172C.mo12271u(1118089825);
            if (heading != null) {
                String text = heading.getEgdsStylizedTextFragment().getText();
                um0 um0Var = um0.f202304k;
                C62931l.m195906b(null, new EgdsHeading(text, um0Var), EnumC39133a.f151749g, um0Var, 0, interfaceC3048aMo12172C, 3456, 17);
            }
            interfaceC3048aMo12172C.mo12262r();
            AndroidProductDetailPageReviewsOverviewComponentQuery.NoResultsMessage noResultsMessage = reviewsOverview != null ? reviewsOverview.getNoResultsMessage() : null;
            interfaceC3048aMo12172C.mo12271u(1118101217);
            if (noResultsMessage != null) {
                C18465v0.m46468a(noResultsMessage.getEgdsStylizedTextFragment().getText(), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104569G0(modifier3, reviewsOverview, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G0 */
    public static final Unit m104569G0(Modifier modifier, AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104567F0(modifier, reviewsOverview, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104571H0(androidx.compose.p019ui.Modifier r22, final boolean r23, final boolean r24, final i00.AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in2.C34987d1.m104571H0(androidx.compose.ui.Modifier, boolean, boolean, i00.a$o, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104572I(final k00.PopUpMessageFragment r17, kotlin.jvm.functions.Function1<? super in2.AbstractC35023u, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in2.C34987d1.m104572I(k00.i, kotlin.jvm.functions.Function1, androidx.compose.material.f2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I0 */
    public static final Unit m104573I0(Modifier modifier, boolean z14, boolean z15, AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104571H0(modifier, z14, z15, reviewsOverview, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m104574J(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m104576K(PopUpMessageFragment popUpMessageFragment, Function1 function1, C2738f2 c2738f2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104572I(popUpMessageFragment, function1, c2738f2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104578L(androidx.compose.p019ui.Modifier r23, k00.EgdsInlineLinkFragment r24, kotlin.jvm.functions.Function1<? super in2.AbstractC35023u, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in2.C34987d1.m104578L(androidx.compose.ui.Modifier, k00.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L0 */
    public static final String m104579L0(List<AndroidProductDetailPageReviewsOverviewComponentQuery.TnlField> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((AndroidProductDetailPageReviewsOverviewComponentQuery.TnlField) next).getKey(), str)) {
                break;
            }
        }
        AndroidProductDetailPageReviewsOverviewComponentQuery.TnlField tnlField = (AndroidProductDetailPageReviewsOverviewComponentQuery.TnlField) next;
        if (tnlField != null) {
            return tnlField.getValue();
        }
        return null;
    }

    /* renamed from: M */
    public static final Unit m104580M(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m104581N(EgdsInlineLinkFragment egdsInlineLinkFragment, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = egdsInlineLinkFragment.getAction().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m104582O(Function1 function1, EgdsInlineLinkFragment egdsInlineLinkFragment) {
        function1.invoke(new AbstractC35023u.PopupMoreInformationClicked(egdsInlineLinkFragment.getAction().getResource().getValue()));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m104583P(Modifier modifier, EgdsInlineLinkFragment egdsInlineLinkFragment, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104578L(modifier, egdsInlineLinkFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m104584Q(List<PopUpMessageFragment.Content> list, final Function1<? super AbstractC35023u, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        List<PopUpMessageFragment.Content> list2;
        final List<PopUpMessageFragment.Content> list3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-762471784);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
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
            list3 = list;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1066610097);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: in2.r0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34987d1.m104585R((AbstractC35023u) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC35023u, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-762471784, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductDisclaimerPopupCardContent (ProductReviewsOverview.kt:629)");
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ProductSupportingMessageFragment.OnEGDSPlainText onEGDSPlainText = ((PopUpMessageFragment.Content) it.next()).getProductSupportingMessageFragment().getOnEGDSPlainText();
                    if (onEGDSPlainText == null || onEGDSPlainText.getText().length() <= 0) {
                        onEGDSPlainText = null;
                    }
                    interfaceC3048aMo12172C.mo12271u(1066616242);
                    if (onEGDSPlainText != null) {
                        list2 = list;
                        m104587T(C1998d1.m7348k(C3519q2.m15206a(Modifier.INSTANCE, "bottomSheet"), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), list2, function12, interfaceC3048aMo12172C, (i16 << 3) & 1008, 0);
                    } else {
                        list2 = list;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    list = list2;
                }
            }
            list3 = list;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104586S(list3, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m104585R(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m104586S(List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104584Q(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m104587T(Modifier modifier, final List<PopUpMessageFragment.Content> list, final Function1<? super AbstractC35023u, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Function1<? super AbstractC35023u, Unit> function12;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1656989150);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
            }
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1656989150, i18, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductDisclaimerPopupCardContentItem (ProductReviewsOverview.kt:653)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            interfaceC3048aMo12172C.mo12271u(-1858345722);
            for (PopUpMessageFragment.Content content : list) {
                ProductSupportingMessageFragment.OnEGDSPlainText onEGDSPlainText = content.getProductSupportingMessageFragment().getOnEGDSPlainText();
                ProductSupportingMessageFragment.OnEGDSInlineLink onEGDSInlineLink = null;
                if (onEGDSPlainText == null || onEGDSPlainText.getText().length() <= 0) {
                    onEGDSPlainText = null;
                }
                interfaceC3048aMo12172C.mo12271u(-1858341001);
                if (onEGDSPlainText != null) {
                    C18465v0.m46468a(onEGDSPlainText.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "disclaimertext"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
                ProductSupportingMessageFragment.OnEGDSInlineLink onEGDSInlineLink2 = content.getProductSupportingMessageFragment().getOnEGDSInlineLink();
                if (onEGDSInlineLink2 != null && onEGDSInlineLink2.getEgdsInlineLinkFragment().getText().length() > 0) {
                    onEGDSInlineLink = onEGDSInlineLink2;
                }
                interfaceC3048aMo12172C.mo12271u(-1858326481);
                if (onEGDSInlineLink != null) {
                    m104578L(C3519q2.m15206a(Modifier.INSTANCE, "disclaimerurl"), onEGDSInlineLink.getEgdsInlineLinkFragment(), function12, interfaceC3048aMo12172C, (i18 & 896) | 6, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104588U(modifier3, list, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m104588U(Modifier modifier, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104587T(modifier, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m104589V(final String str, final String str2, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(621021777);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(621021777, i15, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewGuestChoiceCard (ProductReviewsOverview.kt:711)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(1413952895, true, new b(function2, str, str2), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272722n, null, null, null, false, false, 124, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104590W(str, str2, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m104590W(String str, String str2, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104589V(str, str2, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104591X(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final i00.AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer r17, kotlin.jvm.functions.Function1<? super in2.AbstractC35023u, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in2.C34987d1.m104591X(androidx.compose.ui.Modifier, i00.a$n, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m104592Y(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final boolean m104593Z(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: a0 */
    public static final void m104595a0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: b0 */
    public static final Unit m104597b0(EgdsStylizedTextFragment egdsStylizedTextFragment, String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = egdsStylizedTextFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility + ", " + str);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m104599c0(final C20475j c20475j, final InterfaceC53449i1 interfaceC53449i1, AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer primaryDisclaimer, Function1 function1) {
        m104595a0(interfaceC53449i1, true);
        C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: in2.v0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C34987d1.m104601d0(c20475j, interfaceC53449i1);
            }
        }, C76975c.m241306c(322568819, true, new c(primaryDisclaimer, function1, c20475j, interfaceC53449i1)), 0, 4, null), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m104601d0(C20475j c20475j, InterfaceC53449i1 interfaceC53449i1) {
        m104595a0(interfaceC53449i1, false);
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m104603e0(Modifier modifier, AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer primaryDisclaimer, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m104591X(modifier, primaryDisclaimer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e4  */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104605f0(@org.jetbrains.annotations.NotNull final i00.AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview r17, final boolean r18, final boolean r19, kotlin.jvm.functions.Function1<? super in2.AbstractC35023u, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in2.C34987d1.m104605f0(i00.a$o, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g0 */
    public static final Unit m104607g0(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m104609h0(AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m104605f0(reviewsOverview, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m104611i0(final AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, final boolean z14, final boolean z15, final Function1<? super AbstractC35023u, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        float fM48517z5;
        float fM48517z52;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1547976274);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(reviewsOverview) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1547976274, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewRatingAndDisclaimer (ProductReviewsOverview.kt:411)");
            }
            final List<AndroidProductDetailPageReviewsOverviewComponentQuery.OverallRating> listM99144h = reviewsOverview.m99144h();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(383487059);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM99144h);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: in2.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34987d1.m104613j0(listM99144h, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1141846131);
            if (listM99144h != null) {
                for (AndroidProductDetailPageReviewsOverviewComponentQuery.OverallRating overallRating : listM99144h) {
                    interfaceC3048aMo12172C.mo12271u(1141847671);
                    EgdsStylizedTextFragment egdsStylizedTextFragment = overallRating.getEgdsStylizedTextFragment();
                    interfaceC3048aMo12172C.mo12271u(322995193);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(reviewsOverview);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = C62919e0.m195866m(egdsStylizedTextFragment.getTheme());
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    EnumC52075c enumC52075c = (EnumC52075c) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(322999284);
                    boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(reviewsOverview);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = C68038n.m213519a(egdsStylizedTextFragment.getWeight());
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    EnumC52076d enumC52076d = (EnumC52076d) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(323003070);
                    boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(reviewsOverview);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = (z14 || z15) ? new AbstractC52073a.g(enumC52076d, enumC52075c, 0, null, 12, null) : new AbstractC52073a.i(enumC52076d, enumC52075c, 0, null, 12, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(egdsStylizedTextFragment.getText(), (AbstractC52073a) objMo12199O4, C3519q2.m15206a(Modifier.INSTANCE, "ratingData"), 0, 1, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 24960, 40);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            AndroidProductDetailPageReviewsOverviewComponentQuery.Superlative superlative = reviewsOverview.getSuperlative();
            interfaceC3048aMo12172C.mo12271u(383525784);
            if (superlative != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "superlative");
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(1038730641);
                    fM48517z52 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1038804049);
                    fM48517z52 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                m104627q0(C1998d1.m7352o(modifierM15206a, 0.0f, fM48517z52, 0.0f, 0.0f, 13, null), z15, superlative, z14, interfaceC3048aMo12172C, ((i16 << 6) & 7168) | ((i16 >> 3) & 112), 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer primaryDisclaimer = reviewsOverview.getPrimaryDisclaimer();
            if (primaryDisclaimer != null) {
                if (z15 || z14) {
                    interfaceC3048aMo12172C.mo12271u(1141902646);
                    fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                } else {
                    interfaceC3048aMo12172C.mo12271u(1141903478);
                    fM48517z5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
                }
                interfaceC3048aMo12172C.mo12262r();
                m104591X(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "primaryDisclaimer"), 0.0f, fM48517z5, 0.0f, 0.0f, 13, null), primaryDisclaimer, function1, interfaceC3048aMo12172C, (i16 >> 3) & 896, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104615k0(reviewsOverview, z14, z15, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m104613j0(List list, InterfaceC77038w clearAndSetSemantics) {
        AndroidProductDetailPageReviewsOverviewComponentQuery.OverallRating overallRating;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = (list == null || (overallRating = (AndroidProductDetailPageReviewsOverviewComponentQuery.OverallRating) CollectionsKt.firstOrNull(list)) == null || (egdsStylizedTextFragment = overallRating.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m104615k0(AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, boolean z14, boolean z15, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m104611i0(reviewsOverview, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m104617l0(Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(76423417);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(76423417, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewSecondaryDisclaimer (ProductReviewsOverview.kt:530)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), modifier3, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | ((i16 << 6) & 896), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104619m0(modifier3, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m104619m0(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104617l0(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m104621n0(Modifier modifier, final AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        AndroidProductDetailPageReviewsOverviewComponentQuery.SectionHeading sectionHeading;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1755839862);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(reviewsOverview) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1755839862, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewSectionHeading (ProductReviewsOverview.kt:475)");
            }
            final EgdsStylizedTextFragment egdsStylizedTextFragment = (reviewsOverview == null || (sectionHeading = reviewsOverview.getSectionHeading()) == null) ? null : sectionHeading.getEgdsStylizedTextFragment();
            if (egdsStylizedTextFragment != null) {
                interfaceC3048aMo12172C.mo12271u(-795176508);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStylizedTextFragment);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: in2.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34987d1.m104623o0(egdsStylizedTextFragment, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(egdsStylizedTextFragment.getText(), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C77028m.m241495c(modifier3, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104625p0(modifier3, reviewsOverview, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m104623o0(EgdsStylizedTextFragment egdsStylizedTextFragment, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, C85702b.m269157a(egdsStylizedTextFragment.getAccessibility(), egdsStylizedTextFragment.getText()));
        C77035t.m241666u0(clearAndSetSemantics, "SECTION_HEADING");
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m104625p0(Modifier modifier, AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104621n0(modifier, reviewsOverview, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final void m104627q0(Modifier modifier, final boolean z14, @NotNull final AndroidProductDetailPageReviewsOverviewComponentQuery.Superlative superlative, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(superlative, "superlative");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(413501979);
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
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(superlative) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(413501979, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewSuperlative (ProductReviewsOverview.kt:496)");
            }
            EgdsStylizedTextFragment egdsStylizedTextFragment = superlative.getEgdsStylizedTextFragment();
            interfaceC3048aMo12172C.mo12271u(-369463690);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(superlative);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C68038n.m213519a(egdsStylizedTextFragment.getWeight());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            EnumC52076d enumC52076d = (EnumC52076d) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-369460652);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(superlative);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C68037m.m213518a(egdsStylizedTextFragment.getTheme());
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            EnumC52075c enumC52075c = (EnumC52075c) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-369457239);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(superlative);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = z15 ? new AbstractC52073a.d(enumC52076d, enumC52075c, 0, null, 12, null) : new AbstractC52073a.e(enumC52076d, enumC52075c, 0, null, 12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            AbstractC52073a abstractC52073a = (AbstractC52073a) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1432024585);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45686b(egdsStylizedTextFragment.getText(), AbstractC52077e.h.f208223b, modifier4, null, true, null, null, C33519j.INSTANCE.m99530f(), interfaceC3048a2, (AbstractC52077e.h.f208232k << 3) | 24576 | ((i16 << 6) & 896), 104);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1432294471);
                C18465v0.m46468a(egdsStylizedTextFragment.getText(), abstractC52073a, modifier4, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | ((i16 << 6) & 896), 56);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104629r0(modifier3, z14, superlative, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r0 */
    public static final Unit m104629r0(Modifier modifier, boolean z14, AndroidProductDetailPageReviewsOverviewComponentQuery.Superlative superlative, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m104627q0(modifier, z14, superlative, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    /* renamed from: s0 */
    public static final void m104631s0(final ReviewCategoryFragment reviewCategoryFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        int i16;
        char c14;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        EgdsStylizedTextFragment egdsStylizedTextFragment2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1812443863);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(reviewCategoryFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1812443863, i15, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewScoreCategories (ProductReviewsOverview.kt:224)");
            }
            if (reviewCategoryFragment == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.h0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return C34987d1.m104633t0(reviewCategoryFragment, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            int i17 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            ReviewCategoryFragment.Heading heading = reviewCategoryFragment.getHeading();
            C69229c.m216329c(null, (heading == null || (egdsStylizedTextFragment2 = heading.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment2.getText(), true, interfaceC3048aMo12172C, 384, 1);
            float f14 = 0.0f;
            ?? r44 = 1;
            Modifier modifierM7555a = C2042r0.m7555a(C2043r1.m7573h(companion, 0.0f, 1, null), EnumC2048t0.Min);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            List<ReviewCategoryFragment.Category> listM115383a = reviewCategoryFragment.m115383a();
            interfaceC3048aMo12172C.mo12271u(-1921448936);
            if (listM115383a != null) {
                Iterator it = listM115383a.iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    final ReviewCategoryFragment.Category category = (ReviewCategoryFragment.Category) next;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion4, 1.0f, false, 2, null);
                    interfaceC3048aMo12172C.mo12271u(-112284993);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion5 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion5.m12453a()) {
                        objMo12199O = new Function1() { // from class: in2.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C34987d1.m104635u0((InterfaceC77038w) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241497e = C77028m.m241497e(modifierM7538e, r44, (Function1) objMo12199O);
                    interfaceC3048aMo12172C.mo12271u(-112283234);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(category);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion5.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: in2.j0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C34987d1.m104637v0(category, (InterfaceC77038w) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, i17);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
                    InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion6.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    Modifier modifierM7573h = C2043r1.m7573h(companion4, f14, r44, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i24 = C18518c.f60318b;
                    Modifier modifierM7352o2 = C1998d1.m7352o(modifierM7573h, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i24), 7, null);
                    ReviewCategoryFragment.CategoryScore categoryScore = category.getCategoryScore();
                    String text = (categoryScore == null || (egdsStylizedTextFragment = categoryScore.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getText();
                    if (text == null) {
                        text = "";
                    }
                    EnumC52076d enumC52076d = EnumC52076d.f208149f;
                    C33519j.Companion companion7 = C33519j.INSTANCE;
                    float f15 = f14;
                    int i25 = i18;
                    int i26 = r44;
                    Iterator it4 = it;
                    C2038p1 c2038p12 = c2038p1;
                    C18465v0.m46468a(text, new AbstractC52073a.d(enumC52076d, null, companion7.m99525a(), null, 10, null), modifierM7352o2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
                    C18465v0.m46468a(category.getCategoryType().getEgdsStylizedTextFragment().getText(), new AbstractC52073a.c(null, null, companion7.m99525a(), null, 11, null), C2043r1.m7573h(companion4, f15, i26, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12271u(-1921408836);
                    if (i25 < reviewCategoryFragment.m115383a().size() - i26) {
                        obj = null;
                        c14 = 2;
                        i16 = 0;
                        BoxKt.m7200a(C1882e.m6778d(C2043r1.m7557A(C1998d1.m7350m(C2043r1.m7569d(companion4, f15, i26, null), c18518c.m48112A5(interfaceC3048aMo12172C, i24), f15, 2, null), c18518c.m48396k4(interfaceC3048aMo12172C, i24)), ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getOutlineVariant(), null, 2, null), interfaceC3048aMo12172C, 0);
                    } else {
                        obj = null;
                        i16 = 0;
                        c14 = 2;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i17 = i16;
                    f14 = f15;
                    c2038p1 = c2038p12;
                    i18 = i19;
                    it = it4;
                    r44 = i26;
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: in2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C34987d1.m104639w0(reviewCategoryFragment, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final Unit m104633t0(ReviewCategoryFragment reviewCategoryFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104631s0(reviewCategoryFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m104635u0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m104637v0(ReviewCategoryFragment.Category category, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = category.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241666u0(clearAndSetSemantics, "SCORE_CATEGORY");
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m104639w0(ReviewCategoryFragment reviewCategoryFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104631s0(reviewCategoryFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104641x0(androidx.compose.p019ui.Modifier r29, @org.jetbrains.annotations.NotNull final i00.AndroidProductDetailPageReviewsOverviewComponentQuery.Data r30, kotlin.jvm.functions.Function1<? super in2.AbstractC35023u, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in2.C34987d1.m104641x0(androidx.compose.ui.Modifier, i00.a$d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y0 */
    public static final void m104643y0(@NotNull final AbstractC76863d<AndroidProductDetailPageReviewsOverviewComponentQuery.Data> result, final Function1<? super AbstractC35023u, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1874335647);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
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
                interfaceC3048aMo12172C.mo12271u(1621826273);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: in2.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34987d1.m104645z0((AbstractC35023u) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super AbstractC35023u, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1874335647, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewsOverview (ProductReviewsOverview.kt:108)");
            }
            if (!(result instanceof AbstractC76863d.Error) && !(result instanceof AbstractC76863d.Loading)) {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                m104641x0(null, (AndroidProductDetailPageReviewsOverviewComponentQuery.Data) ((AbstractC76863d.Success) result).mo240752a(), function12, interfaceC3048aMo12172C, (i16 << 3) & 896, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34987d1.m104561C0(result, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z0 */
    public static final Unit m104645z0(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
