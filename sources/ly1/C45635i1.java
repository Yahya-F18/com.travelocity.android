package ly1;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2797q1;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.destination.navigation.ScreenKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xy1.WishlistButton;

/* compiled from: WishlistToggle.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aI\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001aO\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aE\u0010\u001a\u001a\u00020\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a1\u0010\u001c\u001a\u00020\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010\u001f\u001a\u00020\u001e2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b!\u0010\"\u001a\u000f\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lxy1/i1;", "data", "Ln0/d3;", "", "", "", "savedDestinations", "Lkotlin/Function0;", "", "onClickSaveToWishlist", "q", "(Landroidx/compose/ui/Modifier;Lxy1/i1;Ln0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "selected", "La0/l;", "source", "onSelectionChanged", "m", "(Landroidx/compose/ui/Modifier;Ln0/d3;La0/l;Lxy1/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "u", "(Landroidx/compose/runtime/a;I)J", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "onSelectClickLabel", "onUnSelectClickLabel", "k", "(Ln0/d3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "h", "(Ln0/d3;Lxy1/i1;Landroidx/compose/runtime/a;I)V", "Lh1/c;", Defaults.ABLY_VERSION_PARAM, "(Ln0/d3;Lxy1/i1;Landroidx/compose/runtime/a;I)Lh1/c;", "w", "(Lxy1/i1;Landroidx/compose/runtime/a;I)J", "", "x", "(Landroidx/compose/runtime/a;I)F", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly1.i1 */
/* loaded from: classes18.dex */
public final class C45635i1 {

    /* compiled from: WishlistToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ly1.i1$a */
    public static final class a implements Function4<InterfaceC1804c, InterfaceC53426d3<? extends Map<String, ? extends Boolean>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ WishlistButton f183265d;

        public a(WishlistButton wishlistButton) {
            this.f183265d = wishlistButton;
        }

        /* renamed from: a */
        public final void m143797a(InterfaceC1804c AnimatedContent, InterfaceC53426d3<? extends Map<String, Boolean>> selectedState, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            Intrinsics.checkNotNullParameter(selectedState, "selectedState");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1066886514, i14, -1, "com.eg.shareduicomponents.destination.common.AnimatedFavoriteIcon.<anonymous> (WishlistToggle.kt:158)");
            }
            AbstractC31158c abstractC31158cM143794v = C45635i1.m143794v(selectedState, this.f183265d, interfaceC3048a, (i14 >> 3) & 14);
            boolean zM123810e = Intrinsics.m123810e(selectedState.getValue().get(this.f183265d.getPlaceId()), Boolean.TRUE);
            String description = null;
            if (zM123810e) {
                Icon buttonEnable = this.f183265d.getButtonEnable();
                if (buttonEnable != null) {
                    description = buttonEnable.getDescription();
                }
            } else {
                Icon buttonDisable = this.f183265d.getButtonDisable();
                if (buttonDisable != null) {
                    description = buttonDisable.getDescription();
                }
            }
            C2801r1.m11139a(abstractC31158cM143794v, description, C3519q2.m15206a(C2043r1.m7580o(Modifier.INSTANCE, C42759h.m134762p(C18518c.f60317a.m48212N1(interfaceC3048a, C18518c.f60318b) * C45635i1.m143796x(interfaceC3048a, 0))), "EGDSTeamFavoriteIcon"), C45635i1.m143795w(this.f183265d, interfaceC3048a, 0), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, InterfaceC53426d3<? extends Map<String, ? extends Boolean>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m143797a(interfaceC1804c, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: WishlistToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ly1.i1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f183266d;

        /* renamed from: e */
        public final /* synthetic */ WishlistButton f183267e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, WishlistButton wishlistButton) {
            this.f183266d = interfaceC53426d3;
            this.f183267e = wishlistButton;
        }

        /* renamed from: a */
        public final void m143798a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1440224880, i14, -1, "com.eg.shareduicomponents.destination.common.WishlistIconButton.<anonymous> (WishlistToggle.kt:105)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier.Companion companion = Modifier.INSTANCE;
            long jM143793u = C45635i1.m143793u(interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7580o = C2043r1.m7580o(C1882e.m6777c(companion, jM143793u, C2329e.m8720d(c18518c.m48196L1(interfaceC3048a, i15))), C42759h.m134762p(c18518c.m48204M1(interfaceC3048a, i15) * C45635i1.m143796x(interfaceC3048a, 0)));
            InterfaceC53426d3<Map<String, Boolean>> interfaceC53426d3 = this.f183266d;
            WishlistButton wishlistButton = this.f183267e;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7580o);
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
            C45635i1.m143780h(interfaceC53426d3, wishlistButton, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m143798a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m143780h(InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final WishlistButton wishlistButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-653762118);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistButton) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53426d32 = interfaceC53426d3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-653762118, i15, -1, "com.eg.shareduicomponents.destination.common.AnimatedFavoriteIcon (WishlistToggle.kt:145)");
            }
            interfaceC3048aMo12172C.mo12271u(-435278956);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ly1.g1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45635i1.m143781i((InterfaceC1809e) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC53426d32 = interfaceC53426d3;
            C1802b.m6341a(interfaceC53426d32, null, (Function1) objMo12199O, null, "IconAnimation", null, C76975c.m241308e(-1066886514, true, new a(wishlistButton), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 1597824, 42);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45635i1.m143782j(interfaceC53426d32, wishlistButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final C1827n m143781i(InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return new C1827n(C1836s.m6526s(C76914j.m240972l(0.3f, 170.0f, null, 4, null), 0.8f, 0L, 4, null), C1836s.m6528u(C76914j.m240970j(0, 1, null), 0.0f, 0L, 6, null), 0.0f, null, 12, null);
    }

    /* renamed from: j */
    public static final Unit m143782j(InterfaceC53426d3 interfaceC53426d3, WishlistButton wishlistButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143780h(interfaceC53426d3, wishlistButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m143783k(final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final String str, final String str2, final String str3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1574484598);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1574484598, i15, -1, "com.eg.shareduicomponents.destination.common.AnnounceForAccessibility (WishlistToggle.kt:134)");
            }
            ((View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k())).getRootView().announceForAccessibility(Intrinsics.m123810e(interfaceC53426d3.getValue().get(str), Boolean.TRUE) ? str2 : str3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45635i1.m143784l(interfaceC53426d3, str, str2, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m143784l(InterfaceC53426d3 interfaceC53426d3, String str, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143783k(interfaceC53426d3, str, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m143785m(final Modifier modifier, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, InterfaceC0016l interfaceC0016l, final WishlistButton wishlistButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC0016l interfaceC0016l2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(64262796);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistButton) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC0016l2 = interfaceC0016l;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(64262796, i15, -1, "com.eg.shareduicomponents.destination.common.WishlistIconButton (WishlistToggle.kt:92)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7580o(modifier, C42759h.m134762p(C18518c.f60317a.m48220O1(interfaceC3048aMo12172C, C18518c.f60318b) * m143796x(interfaceC3048aMo12172C, 0))), "WishlistIconButton");
            interfaceC3048aMo12172C.mo12271u(1105810727);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(wishlistButton);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ly1.c1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45635i1.m143786n(interfaceC53426d3, wishlistButton, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(1105802054);
            boolean z14 = (57344 & i15) == 16384;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ly1.d1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45635i1.m143787o(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC0016l2 = interfaceC0016l;
            C2797q1.m11118a((Function0) objMo12199O2, modifierM241498f, false, interfaceC0016l2, C76975c.m241308e(1440224880, true, new b(interfaceC53426d3, wishlistButton), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 3) & 7168) | 24576, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC0016l interfaceC0016l3 = interfaceC0016l2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45635i1.m143788p(modifier, interfaceC53426d3, interfaceC0016l3, wishlistButton, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m143786n(InterfaceC53426d3 interfaceC53426d3, WishlistButton wishlistButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241656p0(semantics, Intrinsics.m123810e(((Map) interfaceC53426d3.getValue()).get(wishlistButton.getPlaceId()), Boolean.TRUE));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m143787o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m143788p(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC0016l interfaceC0016l, WishlistButton wishlistButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143785m(modifier, interfaceC53426d3, interfaceC0016l, wishlistButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m143789q(Modifier modifier, @NotNull final WishlistButton data, @NotNull final InterfaceC53426d3<? extends Map<String, Boolean>> savedDestinations, @NotNull final Function0<Unit> onClickSaveToWishlist, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        final Modifier modifier4;
        AbstractC82436f.Leading leading;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(savedDestinations, "savedDestinations");
        Intrinsics.checkNotNullParameter(onClickSaveToWishlist, "onClickSaveToWishlist");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1983277874);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(savedDestinations) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClickSaveToWishlist) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1983277874, i18, -1, "com.eg.shareduicomponents.destination.common.WishlistToggle (WishlistToggle.kt:46)");
            }
            String placeId = data.getPlaceId();
            Icon buttonEnable = data.getButtonEnable();
            String description = buttonEnable != null ? buttonEnable.getDescription() : null;
            Icon buttonDisable = data.getButtonDisable();
            String description2 = buttonDisable != null ? buttonDisable.getDescription() : null;
            int i19 = i18 >> 6;
            m143783k(savedDestinations, placeId, description, description2, interfaceC3048aMo12172C, i19 & 14);
            interfaceC3048aMo12172C.mo12271u(7731555);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Icon buttonEnable2 = data.getButtonEnable();
            String title = buttonEnable2 != null ? buttonEnable2.getTitle() : null;
            if (title == null || title.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(239773377);
                modifier3 = modifier5;
                m143785m(modifier3, savedDestinations, interfaceC0016l, data, onClickSaveToWishlist, interfaceC3048aMo12172C, (i18 & 14) | 384 | ((i18 >> 3) & 112) | ((i18 << 6) & 7168) | (57344 & (i18 << 3)));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(240027608);
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                if (Intrinsics.m123810e(savedDestinations.getValue().get(data.getPlaceId()), Boolean.TRUE)) {
                    interfaceC3048aMo12172C.mo12271u(240266401);
                    Icon buttonEnable3 = data.getButtonEnable();
                    String token = buttonEnable3 != null ? buttonEnable3.getToken() : null;
                    Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                    leading = numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), null, 2, null) : new AbstractC82436f.Leading(C18515R.drawable.icon__check, null, 2, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(240499490);
                    Icon buttonDisable2 = data.getButtonDisable();
                    String token2 = buttonDisable2 != null ? buttonDisable2.getToken() : null;
                    Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048aMo12172C, 0, 1);
                    leading = numM195972m2 != null ? new AbstractC82436f.Leading(numM195972m2.intValue(), null, 2, null) : new AbstractC82436f.Leading(C18515R.drawable.icon__add, null, 2, null);
                    interfaceC3048aMo12172C.mo12262r();
                }
                AbstractC82436f.Leading leading2 = leading;
                Icon buttonEnable4 = data.getButtonEnable();
                EGDSButtonKt.m45617f(new EGDSButtonAttributes(secondary, leading2, buttonEnable4 != null ? buttonEnable4.getTitle() : null, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null), onClickSaveToWishlist, C3519q2.m15206a(modifier5, "WishlistButton"), null, interfaceC3048aMo12172C, i19 & 112, 8);
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier5;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45635i1.m143790r(modifier4, data, savedDestinations, onClickSaveToWishlist, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m143790r(Modifier modifier, WishlistButton wishlistButton, InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143789q(modifier, wishlistButton, interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final long m143793u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-872265224);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-872265224, i14, -1, "com.eg.shareduicomponents.destination.common.favoriteBackgroundColor (WishlistToggle.kt:123)");
        }
        long surfaceLowElevation = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSurfaceLowElevation();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return surfaceLowElevation;
    }

    /* renamed from: v */
    public static final AbstractC31158c m143794v(InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, WishlistButton wishlistButton, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC31158c abstractC31158cM223049c;
        interfaceC3048a.mo12271u(-137985222);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-137985222, i14, -1, "com.eg.shareduicomponents.destination.common.favoriteIcon (WishlistToggle.kt:177)");
        }
        Icon buttonEnable = wishlistButton.getButtonEnable();
        String token = buttonEnable != null ? buttonEnable.getToken() : null;
        interfaceC3048a.mo12271u(-946661242);
        Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
        interfaceC3048a.mo12262r();
        int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__favorite;
        Icon buttonDisable = wishlistButton.getButtonDisable();
        String token2 = buttonDisable != null ? buttonDisable.getToken() : null;
        interfaceC3048a.mo12271u(-946658266);
        Integer numM195972m2 = token2 != null ? C62963h.m195972m(token2, null, interfaceC3048a, 0, 1) : null;
        interfaceC3048a.mo12262r();
        int iIntValue2 = numM195972m2 != null ? numM195972m2.intValue() : C18515R.drawable.icon__favorite_border;
        if (Intrinsics.m123810e(interfaceC53426d3.getValue().get(wishlistButton.getPlaceId()), Boolean.TRUE)) {
            interfaceC3048a.mo12271u(-946654925);
            abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-946653740);
            abstractC31158cM223049c = C71326e.m223049c(iIntValue2, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158cM223049c;
    }

    /* renamed from: w */
    public static final long m143795w(@NotNull WishlistButton data, InterfaceC3048a interfaceC3048a, int i14) {
        long jM46840E1;
        Intrinsics.checkNotNullParameter(data, "data");
        interfaceC3048a.mo12271u(2098987130);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2098987130, i14, -1, "com.eg.shareduicomponents.destination.common.favoriteIconColor (WishlistToggle.kt:187)");
        }
        Icon buttonEnable = data.getButtonEnable();
        if (Intrinsics.m123810e(buttonEnable != null ? buttonEnable.getToken() : null, "icon__favorite")) {
            interfaceC3048a.mo12271u(939397567);
            jM46840E1 = C18516a.f60310a.m47313W6(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(939458761);
            jM46840E1 = C18516a.f60310a.m46840E1(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46840E1;
    }

    /* renamed from: x */
    public static final float m143796x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1083287672);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1083287672, i14, -1, "com.eg.shareduicomponents.destination.common.getSystemFontScale (WishlistToggle.kt:196)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }
}
