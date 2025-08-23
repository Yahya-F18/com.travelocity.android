package ge2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.LodgingCardData;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import id2.C34076g0;
import java.util.List;
import java.util.Map;
import jr3.C37921a;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld2.BottomSheetImageDataM2;
import ld2.CompareActionStatusTemplate;
import ld2.LodgingCompareActionSheetItemTemplate;
import md0.PropertySearchCriteriaInput;
import mv.LodgingCompareActionSheetToolbarFragment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import qd2.GalleryData;
import qd2.ImageMediaItem;
import qd2.MediaSectionData;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: PropertyCompareBottomSheetContentM2.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aL\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\f\u0010\u0019\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lge2/c0;", "viewModel", "", "isLoggedIn", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Lmd0/w23;", "searchCriteriaInput", "k", "(Lge2/c0;ZLkotlin/jvm/functions/Function1;Lmd0/w23;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Lld2/d;", "x", "(Lge2/c0;Landroid/content/Context;)Lld2/d;", "", "listSize", "maxCount", "", "y", "(Landroid/content/Context;II)Ljava/lang/String;", "composableToolbarHeight", "Lid2/g0;", "viewModelM2", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ge2.q0 */
/* loaded from: classes19.dex */
public final class C29758q0 {
    /* renamed from: k */
    public static final void m88712k(@NotNull final C29729c0 viewModel, final boolean z14, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, final PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        boolean z15;
        PropertySearchCriteriaInput propertySearchCriteriaInput2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(335916017);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        } else {
            z15 = z14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            propertySearchCriteriaInput2 = propertySearchCriteriaInput;
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput2) ? 2048 : 1024;
        } else {
            propertySearchCriteriaInput2 = propertySearchCriteriaInput;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(335916017, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.PropertyCompareM2BottomSheetContent (PropertyCompareBottomSheetContentM2.kt:29)");
            }
            CompareActionStatusTemplate compareActionStatusTemplateM88725x = m88725x(viewModel, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            int iMo6765w1 = (int) ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(C18518c.f60317a.m48185J6(interfaceC3048aMo12172C, C18518c.f60318b) * C29769w.m88820g(interfaceC3048aMo12172C, 0)));
            interfaceC3048aMo12172C.mo12271u(367379365);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(iMo6765w1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367382748);
            int i16 = i15 & 14;
            boolean z16 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ge2.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C29758q0.m88722u(viewModel, ((Integer) obj).intValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367386487);
            boolean z17 = i16 == 4;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ge2.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29758q0.m88723v(viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367389925);
            int i17 = i15 & 896;
            boolean z18 = i17 == 256;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: ge2.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29758q0.m88724w(interaction, interfaceC53434f1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function02 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367398691);
            boolean z19 = i17 == 256;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z19 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: ge2.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29758q0.m88713l(interaction, interfaceC53434f1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function0 function03 = (Function0) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367407360);
            boolean z24 = i17 == 256;
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (z24 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: ge2.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29758q0.m88714m(interaction, interfaceC53434f1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            Function0 function04 = (Function0) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367415871);
            boolean z25 = i17 == 256;
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (z25 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function0() { // from class: ge2.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29758q0.m88715n(interaction, interfaceC53434f1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            Function0 function05 = (Function0) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367424614);
            boolean z26 = i16 == 4;
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (z26 || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: ge2.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29758q0.m88716o(viewModel, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            Function1 function12 = (Function1) objMo12199O8;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(367435289);
            boolean z27 = i16 == 4;
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (z27 || objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new Function1() { // from class: ge2.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29758q0.m88717p(viewModel, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            Function1 function13 = (Function1) objMo12199O9;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(367445785);
            Object objMo12199O10 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O10 == companion.m12453a()) {
                objMo12199O10 = C53513x2.m167685f(new C34076g0(function1, function0, function02, function03, function05, function04, function12, function13, interfaceC74590vM234673a, viewModel.m88653L3()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O10);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O10;
            interfaceC3048aMo12172C.mo12262r();
            C34076g0 c34076g0M88719r = m88719r(interfaceC53449i1);
            LodgingCompareActionSheetToolbarFragment compareActionSheetToolbar = viewModel.getCompareActionSheetToolbar();
            String expandAccessibilityLabel = compareActionSheetToolbar != null ? compareActionSheetToolbar.getExpandAccessibilityLabel() : null;
            LodgingCompareActionSheetToolbarFragment compareActionSheetToolbar2 = viewModel.getCompareActionSheetToolbar();
            c34076g0M88719r.m101511J3(compareActionStatusTemplateM88725x, compareActionSheetToolbar2 != null ? compareActionSheetToolbar2.getCollapseAccessibilityLabel() : null, expandAccessibilityLabel);
            m88719r(interfaceC53449i1).m101510I3(viewModel.getCompareActionSheetToolbar());
            m88719r(interfaceC53449i1).m101507F3(viewModel.getCompareActionSheetAnalytics());
            m88719r(interfaceC53449i1).m101509H3(viewModel.getCompareActionSheetItemTemplate());
            m88719r(interfaceC53449i1).m101506E3(viewModel.getCancelActionButton());
            m88719r(interfaceC53449i1).m101508G3(viewModel.getCompareActionSheetItemTemplate());
            C34076g0 c34076g0M88719r2 = m88719r(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(367490577);
            boolean z28 = i16 == 4;
            Object objMo12199O11 = interfaceC3048aMo12172C.mo12199O();
            if (z28 || objMo12199O11 == companion.m12453a()) {
                objMo12199O11 = new Function0() { // from class: ge2.o0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C29758q0.m88720s(viewModel));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O11);
            }
            interfaceC3048aMo12172C.mo12262r();
            c34076g0M88719r2.m101504C3((Function0) objMo12199O11);
            C34076g0 c34076g0M88719r3 = m88719r(interfaceC53449i1);
            int i18 = ((i15 >> 3) & 896) | i16;
            int i19 = i15 << 6;
            C29759r.m88775y(viewModel, c34076g0M88719r3, propertySearchCriteriaInput2, z15, interaction, interfaceC3048aMo12172C, i18 | (i19 & 7168) | (i19 & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29758q0.m88721t(viewModel, z14, interaction, propertySearchCriteriaInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m88713l(Function1 function1, InterfaceC53434f1 interfaceC53434f1) {
        function1.invoke(new AbstractC7918j1.h(AbstractC7918j1.i.f40606h, Integer.valueOf(m88718q(interfaceC53434f1))));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m88714m(Function1 function1, InterfaceC53434f1 interfaceC53434f1) {
        function1.invoke(new AbstractC7918j1.h(AbstractC7918j1.i.f40604f, Integer.valueOf(m88718q(interfaceC53434f1))));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m88715n(Function1 function1, InterfaceC53434f1 interfaceC53434f1) {
        function1.invoke(new AbstractC7918j1.h(AbstractC7918j1.i.f40605g, Integer.valueOf(m88718q(interfaceC53434f1))));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final BottomSheetImageDataM2 m88716o(C29729c0 c29729c0, int i14) {
        LodgingCardData data;
        MediaSectionData mediaSection;
        GalleryData gallery;
        List<ImageMediaItem> listM193929e;
        boolean z14 = i14 < c29729c0.m88648G3().size();
        IndexedProperty indexedProperty = (IndexedProperty) CollectionsKt.m123365x0(c29729c0.m88648G3(), i14);
        return new BottomSheetImageDataM2(z14, (indexedProperty == null || (data = indexedProperty.getData()) == null || (mediaSection = data.getMediaSection()) == null || (gallery = mediaSection.getGallery()) == null || (listM193929e = gallery.m193929e()) == null) ? null : (ImageMediaItem) CollectionsKt.m123365x0(listM193929e, 0));
    }

    /* renamed from: p */
    public static final LodgingCompareActionSheetItemTemplate m88717p(C29729c0 c29729c0, int i14) {
        LodgingCardData data;
        IndexedProperty indexedProperty = (IndexedProperty) CollectionsKt.m123365x0(c29729c0.m88648G3(), i14);
        String propertyName = (indexedProperty == null || (data = indexedProperty.getData()) == null) ? null : data.getPropertyName();
        if (propertyName == null) {
            propertyName = "";
        }
        return new LodgingCompareActionSheetItemTemplate(propertyName, null);
    }

    /* renamed from: q */
    public static final int m88718q(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: r */
    public static final C34076g0 m88719r(InterfaceC53449i1<C34076g0> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: s */
    public static final int m88720s(C29729c0 c29729c0) {
        return c29729c0.m88648G3().size();
    }

    /* renamed from: t */
    public static final Unit m88721t(C29729c0 c29729c0, boolean z14, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m88712k(c29729c0, z14, function1, propertySearchCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m88722u(C29729c0 c29729c0, int i14) {
        return c29729c0.m88668a4(i14);
    }

    /* renamed from: v */
    public static final Unit m88723v(C29729c0 c29729c0) {
        c29729c0.m88667Z3();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m88724w(Function1 function1, InterfaceC53434f1 interfaceC53434f1) {
        function1.invoke(new AbstractC7918j1.h(AbstractC7918j1.i.f40607i, Integer.valueOf(m88718q(interfaceC53434f1))));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final CompareActionStatusTemplate m88725x(C29729c0 c29729c0, Context context) {
        CompareActionStatusTemplate compareActionStatusTemplate;
        int size = c29729c0.m88648G3().size();
        if (size != 1) {
            Map<Integer, CompareActionStatusTemplate> mapM88689x3 = c29729c0.m88689x3();
            return (mapM88689x3 == null || (compareActionStatusTemplate = mapM88689x3.get(Integer.valueOf(size))) == null) ? new CompareActionStatusTemplate(null, m88726y(context, size, c29729c0.getMaxProperties())) : compareActionStatusTemplate;
        }
        String compareActionPrompt = c29729c0.getCompareActionPrompt();
        if (compareActionPrompt == null) {
            compareActionPrompt = "";
        }
        return new CompareActionStatusTemplate(null, compareActionPrompt);
    }

    /* renamed from: y */
    public static final String m88726y(Context context, int i14, int i15) {
        return C37921a.m113653e(context.getResources().getQuantityString(C9324R.plurals.n_properties_compare_TEMPLATE, i14)).m113661k("num_of_properties", i14).m113661k("max_count", i15).m113657b().toString();
    }
}
