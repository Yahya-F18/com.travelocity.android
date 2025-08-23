package rf2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2724d;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.pricing.C9450R;
import java.util.Iterator;
import java.util.List;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import rf2.C65357d;
import sy.LodgingComplexDialog;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: LodgingComplexAlertDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lsy/k5;", "lodgingComplexDialog", "Lkotlin/Function0;", "", "onDismiss", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/k5;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Lsy/k5;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function2;", "g", "(Lsy/k5;)Lkotlin/jvm/functions/Function2;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rf2.d */
/* loaded from: classes19.dex */
public final class C65357d {

    /* compiled from: LodgingComplexAlertDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rf2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingComplexDialog f261890d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f261891e;

        public a(LodgingComplexDialog lodgingComplexDialog, Function0<Unit> function0) {
            this.f261890d = lodgingComplexDialog;
            this.f261891e = function0;
        }

        /* renamed from: h */
        public static final void m204479h(final Function0<Unit> function0, String str, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1931139100);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1931139100, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.getButtons.<anonymous>.showButton (LodgingComplexAlertDialog.kt:55)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, str, false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(1555154930);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rf2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65357d.a.m204480i(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifier, null, interfaceC3048a, (i14 << 3) & 896, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        }

        /* renamed from: i */
        public static final Unit m204480i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m204481g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-917519141, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.getButtons.<anonymous> (LodgingComplexAlertDialog.kt:50)");
            }
            C2809s0.m11172a(null, C71323b.m223039a(C18515R.color.neutral__400, interfaceC3048a, 0), 0.0f, 0.0f, interfaceC3048a, 0, 13);
            float fM223050a = C71327f.m223050a(C18515R.dimen.spacing__4x, interfaceC3048a, 0);
            float fM223050a2 = C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7349l = C1998d1.m7349l(C2043r1.m7573h(companion, 0.0f, 1, null), fM223050a, fM223050a2);
            LodgingComplexDialog lodgingComplexDialog = this.f261890d;
            Function0<Unit> function0 = this.f261891e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
            if (lodgingComplexDialog.getPrimaryUIButton() != null) {
                interfaceC3048a.mo12271u(-1343524894);
                LodgingComplexDialog.PrimaryUIButton primaryUIButton = lodgingComplexDialog.getPrimaryUIButton();
                UiPrimaryButton uiPrimaryButton = primaryUIButton != null ? primaryUIButton.getUiPrimaryButton() : null;
                if (uiPrimaryButton != null) {
                    m204479h(function0, uiPrimaryButton.getPrimary(), InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1343324727);
                m204479h(function0, C71330i.m223057b(C9450R.string.button_text_ok, interfaceC3048a, 0), InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m204481g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingComplexAlertDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rf2.d$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingComplexDialog f261892d;

        public b(LodgingComplexDialog lodgingComplexDialog) {
            this.f261892d = lodgingComplexDialog;
        }

        /* renamed from: a */
        public final void m204482a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1858323361, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.getContent.<anonymous> (LodgingComplexAlertDialog.kt:86)");
            }
            float fM223050a = C71327f.m223050a(C18515R.dimen.spacing__4x, interfaceC3048a, 0);
            LodgingComplexDialog lodgingComplexDialog = this.f261892d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            List<LodgingComplexDialog.Content> listM220589a = lodgingComplexDialog.m220589a();
            interfaceC3048a.mo12271u(-1704261033);
            if (listM220589a != null) {
                for (LodgingComplexDialog.Content content : listM220589a) {
                    LodgingComplexDialog.Title title = content.getTitle();
                    String text = title != null ? title.getText() : null;
                    interfaceC3048a.mo12271u(-1704259666);
                    if (text != null) {
                        C18400a1.m45685a(null, new EGDSTypographyAttributes(text, null, true, null, null, 0, 58, null), AbstractC52077e.i.f208233b, interfaceC3048a, (AbstractC52077e.i.f208242k << 6) | (EGDSTypographyAttributes.f58720g << 3), 1);
                    }
                    interfaceC3048a.mo12262r();
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, fM223050a), interfaceC3048a, 0);
                    List<String> listM220593a = content.m220593a();
                    interfaceC3048a.mo12271u(-1704246322);
                    if (listM220593a != null) {
                        Iterator<T> it = listM220593a.iterator();
                        while (it.hasNext()) {
                            C18400a1.m45685a(null, new EGDSTypographyAttributes((String) it.next(), null, true, null, null, 0, 58, null), AbstractC52077e.p.f208300b, interfaceC3048a, (AbstractC52077e.p.f208309k << 6) | (EGDSTypographyAttributes.f58720g << 3), 1);
                            C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, fM223050a), interfaceC3048a, 0);
                        }
                    }
                    interfaceC3048a.mo12262r();
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m204482a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m204473c(@NotNull final LodgingComplexDialog lodgingComplexDialog, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(lodgingComplexDialog, "lodgingComplexDialog");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1925826376);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingComplexDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1925826376, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.LodgingComplexAlertDialog (LodgingComplexAlertDialog.kt:33)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LodgingComplexAlertDialog");
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C71327f.m223050a(C18515R.dimen.dialog__corner_radius, interfaceC3048aMo12172C, 0));
            long jM223039a = C71323b.m223039a(C18515R.color.view__primary__background_color, interfaceC3048aMo12172C, 0);
            Function2<InterfaceC3048a, Integer, Unit> function2M204477g = m204477g(lodgingComplexDialog);
            Function2<InterfaceC3048a, Integer, Unit> function2M204476f = m204476f(lodgingComplexDialog, onDismiss);
            interfaceC3048aMo12172C.mo12271u(-1399421181);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rf2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65357d.m204474d(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2724d.m10749a((Function0) objMo12199O, function2M204476f, modifierM15206a, null, function2M204477g, roundedCornerShapeM8720d, jM223039a, 0L, null, interfaceC3048aMo12172C, 384, 392);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rf2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65357d.m204475e(lodgingComplexDialog, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m204474d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m204475e(LodgingComplexDialog lodgingComplexDialog, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204473c(lodgingComplexDialog, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final Function2<InterfaceC3048a, Integer, Unit> m204476f(@NotNull LodgingComplexDialog lodgingComplexDialog, @NotNull Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(lodgingComplexDialog, "lodgingComplexDialog");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        return C76975c.m241306c(-917519141, true, new a(lodgingComplexDialog, onDismiss));
    }

    /* renamed from: g */
    public static final Function2<InterfaceC3048a, Integer, Unit> m204477g(LodgingComplexDialog lodgingComplexDialog) {
        return C76975c.m241306c(-1858323361, true, new b(lodgingComplexDialog));
    }
}
