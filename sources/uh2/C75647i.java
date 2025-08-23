package uh2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import cb3.C7835a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C72578g;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54951c;
import nd3.AbstractC54976y;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71326e;
import p607t1.C71327f;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import uh2.C75647i;
import vb3.AbstractC77610d;
import wc3.AbstractC79166b;

/* compiled from: CustomToolbarActions.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001ac\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u001c\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010!\u001a\u00020 2\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$*\u00020#H\u0001¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010(\u001a\u00020%*\u00020#H\u0001¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b+\u0010,¨\u0006-²\u0006\f\u0010\u0015\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Luh2/y;", "buttonType", "", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", "Luh2/t;", "iconElement", "", PillElement.JSON_PROPERTY_LABEL, "Lnd3/y;", "toolbarType", "Lkotlin/Function0;", "", "onClick", "", "onClickLabel", "m", "(Luh2/y;ZLandroidx/compose/ui/Modifier;Luh2/t;Ljava/lang/CharSequence;Lnd3/y;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "r", "(Luh2/y;ZLandroidx/compose/ui/Modifier;Luh2/t;Lnd3/y;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "isPressed", "i", "(Luh2/y;ZZLandroidx/compose/ui/Modifier;Luh2/t;Landroidx/compose/runtime/a;II)V", "Luh2/w;", "labelDimens", "Landroidx/compose/ui/graphics/Color;", "labelColor", "k", "(Ljava/lang/String;Luh2/w;JLandroidx/compose/runtime/a;I)V", "", "cornerRadius", "Landroidx/compose/foundation/shape/d;", "B", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "Luh2/x;", "Lkotlin/Pair;", "Ll2/h;", "C", "(Luh2/x;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "D", "(Luh2/x;Landroidx/compose/runtime/a;I)F", "elevation", "A", "(Ljava/lang/Integer;Lnd3/y;Landroidx/compose/runtime/a;I)F", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uh2.i */
/* loaded from: classes19.dex */
public final class C75647i {

    /* compiled from: CustomToolbarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uh2.i$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f306436d;

        /* renamed from: e */
        public final /* synthetic */ float f306437e;

        /* renamed from: f */
        public final /* synthetic */ EGDSToolBarButtonSpecs f306438f;

        /* renamed from: g */
        public final /* synthetic */ EGDSToolBarActionIconElement f306439g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC75663y f306440h;

        /* renamed from: i */
        public final /* synthetic */ boolean f306441i;

        /* renamed from: j */
        public final /* synthetic */ CharSequence f306442j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f306443k;

        public a(float f14, float f15, EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, AbstractC75663y abstractC75663y, boolean z14, CharSequence charSequence, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            this.f306436d = f14;
            this.f306437e = f15;
            this.f306438f = eGDSToolBarButtonSpecs;
            this.f306439g = eGDSToolBarActionIconElement;
            this.f306440h = abstractC75663y;
            this.f306441i = z14;
            this.f306442j = charSequence;
            this.f306443k = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m237026a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            AbstractC54951c iconContent;
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-399425604, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.CustomToolBarActionButton.<anonymous> (CustomToolbarActions.kt:109)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7566a = C2043r1.m7566a(companion, this.f306436d, this.f306437e);
            EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs = this.f306438f;
            EGDSToolBarActionIconElement eGDSToolBarActionIconElement = this.f306439g;
            AbstractC75663y abstractC75663y = this.f306440h;
            boolean z14 = this.f306441i;
            CharSequence charSequence = this.f306442j;
            InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f306443k;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7566a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EGDSToolBarButtonIconSpecs iconDimens = eGDSToolBarButtonSpecs.getIconDimens();
            int iconSpacing = iconDimens.getIconSpacing();
            interfaceC3048a.mo12271u(865990751);
            float fM223050a = C71327f.m223050a(iconSpacing, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            C75647i.m237008i(abstractC75663y, z14, C75647i.m237013n(interfaceC53426d3), C2043r1.m7587v(C1998d1.m7352o(companion, 0.0f, 0.0f, fM223050a, 0.0f, 11, null), C42759h.m134762p(C71327f.m223050a(iconDimens.getIconSize(), interfaceC3048a, 0) * C75657s.m237048b(interfaceC3048a, 0))), (eGDSToolBarActionIconElement == null || (iconContent = eGDSToolBarActionIconElement.getIconContent()) == null) ? null : new EGDSToolBarActionIconElement(iconContent, eGDSToolBarActionIconElement.getIconContentDescription(), null, 4, null), interfaceC3048a, AbstractC54951c.f217383a << 12, 0);
            interfaceC3048a.mo12271u(866015165);
            if (charSequence != null) {
                C75647i.m237010k(charSequence.toString(), eGDSToolBarButtonSpecs.getLabelDimens(), C75649k.m237031b(abstractC75663y, z14, C75647i.m237013n(interfaceC53426d3), interfaceC3048a, 0), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m237026a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomToolbarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uh2.i$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarButtonIconSpecs f306444d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarActionIconElement f306445e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC75663y f306446f;

        /* renamed from: g */
        public final /* synthetic */ boolean f306447g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f306448h;

        public b(EGDSToolBarButtonIconSpecs eGDSToolBarButtonIconSpecs, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, AbstractC75663y abstractC75663y, boolean z14, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            this.f306444d = eGDSToolBarButtonIconSpecs;
            this.f306445e = eGDSToolBarActionIconElement;
            this.f306446f = abstractC75663y;
            this.f306447g = z14;
            this.f306448h = interfaceC53426d3;
        }

        /* renamed from: h */
        public static final Unit m237028h(EGDSToolBarActionIconElement eGDSToolBarActionIconElement, InterfaceC77038w semantics) {
            int iconResource;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarActionButtonIcon");
            C75639a0 c75639a0 = C75639a0.f306395a;
            AbstractC54951c iconContent = eGDSToolBarActionIconElement.getIconContent();
            if (iconContent instanceof AbstractC54951c.Icon) {
                iconResource = ((AbstractC54951c.Icon) iconContent).getIconResource();
            } else if (iconContent instanceof AbstractC54951c.Badge) {
                iconResource = ((AbstractC54951c.Badge) iconContent).getIconResource();
            } else {
                if (!(iconContent instanceof AbstractC54951c.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                iconResource = C18376R.drawable.icon__favorite;
            }
            c75639a0.m236995a(semantics, iconResource);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m237029g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1115412179, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.IconOnlyToolbarActionButton.<anonymous> (CustomToolbarActions.kt:191)");
            }
            Modifier modifierM7580o = C2043r1.m7580o(Modifier.INSTANCE, C42759h.m134762p(C71327f.m223050a(this.f306444d.getIconSize(), interfaceC3048a, 0) * C75657s.m237048b(interfaceC3048a, 0)));
            interfaceC3048a.mo12271u(1883522785);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f306445e);
            final EGDSToolBarActionIconElement eGDSToolBarActionIconElement = this.f306445e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uh2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75647i.b.m237028h(eGDSToolBarActionIconElement, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C75647i.m237008i(this.f306446f, this.f306447g, C75647i.m237021v(this.f306448h), C77028m.m241498f(modifierM7580o, false, (Function1) objMo12199O, 1, null), this.f306445e, interfaceC3048a, AbstractC54951c.f217383a << 12, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237029g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final float m236996A(Integer num, AbstractC54976y abstractC54976y, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(803972905);
        if (C3049b.m12463J()) {
            C3049b.m12472S(803972905, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.buttonElevation (CustomToolbarActions.kt:282)");
        }
        int i15 = AbstractC54976y.f217504c;
        int i16 = (i14 >> 3) & 14;
        if (C72578g.m228678l(abstractC54976y, interfaceC3048a, i15 | i16) && C72578g.m228677k(abstractC54976y, interfaceC3048a, i15 | i16) && num != null) {
            float fM223050a = C71327f.m223050a(num.intValue(), interfaceC3048a, i14 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM223050a;
        }
        float fM134762p = C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: B */
    public static final RoundedCornerShape m236997B(Integer num, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-863087947);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-863087947, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.fetchButtonShape (CustomToolbarActions.kt:262)");
        }
        interfaceC3048a.mo12271u(-709544086);
        C42759h c42759hM134760k = num == null ? null : C42759h.m134760k(C71327f.m223050a(num.intValue(), interfaceC3048a, 0));
        interfaceC3048a.mo12262r();
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c42759hM134760k == null ? C18518c.f60317a.m48242R(interfaceC3048a, C18518c.f60318b) : c42759hM134760k.m134769v());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    @NotNull
    /* renamed from: C */
    public static final Pair<C42759h, C42759h> m236998C(@NotNull EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSToolBarButtonSpecs, "<this>");
        interfaceC3048a.mo12271u(1994392544);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1994392544, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.getButtonSizes (CustomToolbarActions.kt:268)");
        }
        float fM134762p = C42759h.m134762p(C71327f.m223050a(eGDSToolBarButtonSpecs.getHeight(), interfaceC3048a, 0) * C75657s.m237048b(interfaceC3048a, 0));
        Integer width = eGDSToolBarButtonSpecs.getWidth();
        C42759h c42759hM134760k = width == null ? null : C42759h.m134760k(C42759h.m134762p(C71327f.m223050a(width.intValue(), interfaceC3048a, 0) * C75657s.m237048b(interfaceC3048a, 0)));
        Pair<C42759h, C42759h> pair = new Pair<>(C42759h.m134760k(fM134762p), C42759h.m134760k(c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* renamed from: D */
    public static final float m236999D(@NotNull EGDSToolBarButtonSpecs eGDSToolBarButtonSpecs, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSToolBarButtonSpecs, "<this>");
        interfaceC3048a.mo12271u(555001233);
        if (C3049b.m12463J()) {
            C3049b.m12472S(555001233, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.getHorizontalSpacing (CustomToolbarActions.kt:275)");
        }
        Integer horizontalSpacing = eGDSToolBarButtonSpecs.getHorizontalSpacing();
        C42759h c42759hM134760k = horizontalSpacing == null ? null : C42759h.m134760k(C71327f.m223050a(horizontalSpacing.intValue(), interfaceC3048a, 0));
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: i */
    public static final void m237008i(final AbstractC75663y abstractC75663y, final boolean z14, final boolean z15, Modifier modifier, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2 = modifier;
        EGDSToolBarActionIconElement eGDSToolBarActionIconElement2 = eGDSToolBarActionIconElement;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-902246968);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(abstractC75663y) ? 4 : 2) | i14;
        } else {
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
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 2048 : 1024;
        }
        int i17 = i15 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSToolBarActionIconElement2) : interfaceC3048aMo12172C.mo12203Q(eGDSToolBarActionIconElement2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                eGDSToolBarActionIconElement2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-902246968, i16, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.ButtonIcon (CustomToolbarActions.kt:214)");
            }
            if (eGDSToolBarActionIconElement2 != null) {
                AbstractC54951c iconContent = eGDSToolBarActionIconElement2.getIconContent();
                if (iconContent instanceof AbstractC54951c.Icon) {
                    interfaceC3048aMo12172C.mo12271u(1526609004);
                    C2801r1.m11139a(C71326e.m223049c(((AbstractC54951c.Icon) eGDSToolBarActionIconElement2.getIconContent()).getIconResource(), interfaceC3048aMo12172C, 0), eGDSToolBarActionIconElement2.getIconContentDescription(), modifier, C75649k.m237033d(abstractC75663y, z14, z15, interfaceC3048aMo12172C, i16 & 1022), interfaceC3048aMo12172C, (i16 >> 3) & 896, 0);
                    modifier2 = modifier;
                    interfaceC3048aMo12172C.mo12262r();
                } else if (iconContent instanceof AbstractC54951c.Badge) {
                    interfaceC3048aMo12172C.mo12271u(1527006362);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier2);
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
                    C7810a.m32195a(((AbstractC54951c.Badge) eGDSToolBarActionIconElement2.getIconContent()).getBadgeType(), null, null, new AbstractC79166b.a(((AbstractC54951c.Badge) eGDSToolBarActionIconElement2.getIconContent()).getIconResource(), null, null, 6, null), eGDSToolBarActionIconElement2.getIconContentDescription(), interfaceC3048aMo12172C, AbstractC77610d.Notification.f316504e | (AbstractC79166b.a.f326108e << 9), 6);
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(iconContent instanceof AbstractC54951c.a)) {
                        interfaceC3048aMo12172C.mo12271u(-1751872018);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1527407843);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final EGDSToolBarActionIconElement eGDSToolBarActionIconElement3 = eGDSToolBarActionIconElement2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uh2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75647i.m237009j(abstractC75663y, z14, z15, modifier2, eGDSToolBarActionIconElement3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m237009j(AbstractC75663y abstractC75663y, boolean z14, boolean z15, Modifier modifier, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237008i(abstractC75663y, z14, z15, modifier, eGDSToolBarActionIconElement, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m237010k(final String str, final EGDSToolBarButtonLabelSpecs eGDSToolBarButtonLabelSpecs, final long j14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1756525868);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSToolBarButtonLabelSpecs) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1756525868, i15, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.ButtonLabel (CustomToolbarActions.kt:246)");
            }
            if (eGDSToolBarButtonLabelSpecs == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "toolbarActionLabel"), j14, 0L, null, null, null, C42774w.m134876f(0), null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 1, 0, null, C7835a.m32277c(C72522f.f292892a.m228463L0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 & 14) | 12582960 | (i15 & 896), 3072, 56696);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uh2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75647i.m237011l(str, eGDSToolBarButtonLabelSpecs, j14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m237011l(String str, EGDSToolBarButtonLabelSpecs eGDSToolBarButtonLabelSpecs, long j14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237010k(str, eGDSToolBarButtonLabelSpecs, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237012m(@org.jetbrains.annotations.NotNull final uh2.AbstractC75663y r33, final boolean r34, androidx.compose.p019ui.Modifier r35, uh2.EGDSToolBarActionIconElement r36, java.lang.CharSequence r37, @org.jetbrains.annotations.NotNull final nd3.AbstractC54976y r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r39, java.lang.String r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uh2.C75647i.m237012m(uh2.y, boolean, androidx.compose.ui.Modifier, uh2.t, java.lang.CharSequence, nd3.y, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final boolean m237013n(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final Unit m237014o(EGDSToolBarActionIconElement eGDSToolBarActionIconElement, String str, final Function0 function0, InterfaceC77038w semantics) {
        AbstractC54951c iconContent;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "toolbarActionButton");
        if (eGDSToolBarActionIconElement != null && (iconContent = eGDSToolBarActionIconElement.getIconContent()) != null) {
            if (iconContent instanceof AbstractC54951c.Icon) {
                C75639a0.f306395a.m236995a(semantics, ((AbstractC54951c.Icon) iconContent).getIconResource());
            } else if (iconContent instanceof AbstractC54951c.Badge) {
                C75639a0.f306395a.m236995a(semantics, ((AbstractC54951c.Badge) iconContent).getIconResource());
            } else if (!(iconContent instanceof AbstractC54951c.a)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        C77035t.m241591A(semantics, str, new Function0() { // from class: uh2.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C75647i.m237015p(function0));
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final boolean m237015p(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* renamed from: q */
    public static final Unit m237016q(AbstractC75663y abstractC75663y, boolean z14, Modifier modifier, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, CharSequence charSequence, AbstractC54976y abstractC54976y, Function0 function0, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237012m(abstractC75663y, z14, modifier, eGDSToolBarActionIconElement, charSequence, abstractC54976y, function0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237017r(@org.jetbrains.annotations.NotNull final uh2.AbstractC75663y r30, final boolean r31, androidx.compose.p019ui.Modifier r32, uh2.EGDSToolBarActionIconElement r33, @org.jetbrains.annotations.NotNull final nd3.AbstractC54976y r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r35, java.lang.String r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uh2.C75647i.m237017r(uh2.y, boolean, androidx.compose.ui.Modifier, uh2.t, nd3.y, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m237018s(String str, final Function0 function0, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "toolbarIconOnlyActionButton");
        C77035t.m241591A(semantics, str, new Function0() { // from class: uh2.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C75647i.m237019t(function0));
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m237019t(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* renamed from: u */
    public static final Unit m237020u(AbstractC75663y abstractC75663y, boolean z14, Modifier modifier, EGDSToolBarActionIconElement eGDSToolBarActionIconElement, AbstractC54976y abstractC54976y, Function0 function0, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237017r(abstractC75663y, z14, modifier, eGDSToolBarActionIconElement, abstractC54976y, function0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m237021v(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
