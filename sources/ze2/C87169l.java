package ze2;

import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import cd2.AbstractC7918j1;
import cd2.C7876b;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import dd3.AbstractC21638a;
import dd3.AbstractC21640c;
import dd3.AbstractC21644g;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DestinationInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p325iv.StayOptionsSegmentedControlsQuery;
import p396l2.C42759h;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: LodgingStayOptionsSegmentedControls.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aF\u0010\n\u001a\u00020\t2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001aD\u0010\u0012\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aF\u0010\u0018\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Liv/d$b;", "state", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "i", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "k", "(Landroidx/compose/runtime/a;I)V", "Lmd0/w23;", "searchCriteriaInput", "Lmd0/af0;", "destinationInput", "s", "(Lmd0/w23;Lmd0/af0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lze2/p;", "segmentedControlsData", "Lze2/r;", "segmentedControlsViewModel", "m", "(Lze2/p;Lze2/r;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "u", "(Lze2/p;I)Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ze2.l */
/* loaded from: classes19.dex */
public final class C87169l {
    /* renamed from: i */
    public static final void m273864i(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<StayOptionsSegmentedControlsQuery.Data>> state, @NotNull Function1<? super AbstractC7918j1, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function1<? super AbstractC7918j1, Unit> function1;
        StayOptionsSegmentedControlsQuery.PropertySearch propertySearch;
        List<StayOptionsSegmentedControlsQuery.TnlField> listM106662a;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1728532968);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = interaction;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1728532968, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.stayOptionsSegmentedControls.LodgingStayOptionsSegmentedControls (LodgingStayOptionsSegmentedControls.kt:54)");
            }
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C87175r.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 0, 0);
            interfaceC3048a2.mo12221Z();
            C87175r c87175r = (C87175r) abstractC4086d1M258242e;
            AbstractC76863d<StayOptionsSegmentedControlsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a2.mo12271u(-753509663);
                StayOptionsSegmentedControlsQuery.Data dataMo240752a = state.getValue().mo240752a();
                SegmentedControlsData segmentedControlsDataM273883a = (dataMo240752a == null || (propertySearch = dataMo240752a.getPropertySearch()) == null || (listM106662a = propertySearch.m106662a()) == null) ? null : C87174q.m273883a(listM106662a);
                c87175r.m273889t3(segmentedControlsDataM273883a);
                function1 = interaction;
                m273868m(segmentedControlsDataM273883a, null, function1, interfaceC3048a2, (i15 << 3) & 896, 2);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12262r();
            } else {
                function1 = interaction;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048a2.mo12271u(-753202391);
                    m273866k(interfaceC3048a2, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048a2.mo12271u(391333745);
                        interfaceC3048a2.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a2.mo12271u(-753121605);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ze2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87169l.m273865j(state, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m273865j(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m273864i(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m273866k(InterfaceC3048a interfaceC3048a, final int i14) {
        float fM48112A5;
        InterfaceC2006f1 interfaceC2006f1M7338a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1467775625);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1467775625, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.stayOptionsSegmentedControls.SegmentedControlLoadingBar (LodgingStayOptionsSegmentedControls.kt:72)");
            }
            boolean zBooleanValue = ((Boolean) interfaceC3048aMo12172C.mo12231e(C66903q.m209716O())).booleanValue();
            if (zBooleanValue) {
                interfaceC3048aMo12172C.mo12271u(-410549233);
                fM48112A5 = C7876b.f40408a.m32354a(interfaceC3048aMo12172C, 6);
            } else {
                interfaceC3048aMo12172C.mo12271u(-410548091);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float fM134762p = C42759h.m134762p(C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp) - fM48112A5);
            if (zBooleanValue) {
                interfaceC3048aMo12172C.mo12271u(-410543430);
                interfaceC2006f1M7338a = C1998d1.m7339b(C7876b.f40408a.m32354a(interfaceC3048aMo12172C, 6), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-410540289);
                interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C1882e.m6778d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m13137g(), null, 2, null), interfaceC2006f1M7338a), "segmentedControlsLoadingBar");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC21644g.a aVar = AbstractC21644g.a.f74852b;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18449p0.m46232b(false, aVar, null, 0, false, null, new AbstractC21640c.Rounded(c18518c.m48337d1(interfaceC3048aMo12172C, i15), null), new AbstractC21638a.SizeValue(c18518c.m48485v5(interfaceC3048aMo12172C, i15), fM134762p, null), C87159b.f360796a.m273851a(), interfaceC3048aMo12172C, (AbstractC21644g.a.f74853c << 3) | 100663302 | (AbstractC21640c.Rounded.f74835c << 18) | (AbstractC21638a.SizeValue.f74827c << 21), 60);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ze2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87169l.m273867l(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m273867l(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m273866k(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a6  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273868m(final ze2.SegmentedControlsData r28, ze2.C87175r r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ze2.C87169l.m273868m(ze2.p, ze2.r, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m273869n(SegmentedControlsData segmentedControlsData, InterfaceC74590v interfaceC74590v) {
        if (segmentedControlsData != null) {
            segmentedControlsData.m273881a();
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m273870o(SegmentedControlsData segmentedControlsData, InterfaceC53434f1 interfaceC53434f1, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (segmentedControlsData != null) {
            segmentedControlsData.m273882b();
        }
        C77035t.m241632d0(semantics, "");
        C77035t.m241666u0(semantics, "staysOptionsContainer");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m273871p(InterfaceC53434f1 interfaceC53434f1, C87175r c87175r, SegmentedControlsData segmentedControlsData, Function1 function1, InterfaceC74590v interfaceC74590v, int i14) {
        interfaceC53434f1.setIntValue(i14);
        c87175r.m273888s3(i14);
        function1.invoke(new AbstractC7918j1.SegmentedControlsOptionClick(m273876u(segmentedControlsData, i14)));
        if (segmentedControlsData != null) {
            segmentedControlsData.m273881a();
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m273872q(SegmentedControlsData segmentedControlsData, C87175r c87175r, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273868m(segmentedControlsData, c87175r, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final InterfaceC53434f1 m273873r(Integer num) {
        return C53473n2.m167575a(num != null ? num.intValue() : 0);
    }

    /* renamed from: s */
    public static final void m273874s(final PropertySearchCriteriaInput propertySearchCriteriaInput, @NotNull DestinationInput destinationInput, @NotNull Function1<? super AbstractC7918j1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final DestinationInput destinationInput2;
        final Function1<? super AbstractC7918j1, Unit> interaction = function1;
        Intrinsics.checkNotNullParameter(destinationInput, "destinationInput");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-911101954);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(destinationInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            destinationInput2 = destinationInput;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-911101954, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.stayOptionsSegmentedControls.StayOptionsSegmentedControlsBar (LodgingStayOptionsSegmentedControls.kt:101)");
            }
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C87175r.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            C87175r c87175r = (C87175r) abstractC4086d1M258242e;
            int i16 = i15;
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c87175r.m273884o3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            if (((Boolean) C77246a.m242495c(c87175r.m273887r3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue()) {
                destinationInput2 = destinationInput;
                interfaceC3048aMo12172C.mo12271u(1506737754);
                m273868m((SegmentedControlsData) interfaceC53426d3M242495c.getValue(), c87175r, function1, interfaceC3048aMo12172C, i16 & 896, 0);
                interaction = function1;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1506518677);
                C87171n.m273878b(null, destinationInput, AbstractC46506w0.INSTANCE.m146519c(propertySearchCriteriaInput), null, null, null, false, null, null, null, interaction, interfaceC3048aMo12172C, i16 & 112, (i16 >> 6) & 14, 1017);
                destinationInput2 = destinationInput;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
                interaction = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ze2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87169l.m273875t(propertySearchCriteriaInput, destinationInput2, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m273875t(PropertySearchCriteriaInput propertySearchCriteriaInput, DestinationInput destinationInput, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m273874s(propertySearchCriteriaInput, destinationInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: u */
    public static final String m273876u(SegmentedControlsData segmentedControlsData, int i14) {
        if (segmentedControlsData == null) {
            return "any_option";
        }
        segmentedControlsData.m273882b();
        return "any_option";
    }
}
