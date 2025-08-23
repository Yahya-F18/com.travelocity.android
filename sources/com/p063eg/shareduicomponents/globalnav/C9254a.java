package com.p063eg.shareduicomponents.globalnav;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.globalnav.C9254a;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import qc3.AbstractC62206h;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import za3.C87006f;

/* compiled from: GeoLocationConfigPrompt.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001aA\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd3/c;", "textTheme", "Lkotlin/Function1;", "", "", "onDismissClick", "Lkotlin/Function0;", "onEnableLocationClickCallBack", "g", "(Lmd3/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "k", "(Lmd3/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;I)V", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lke/l;", "o", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)Lke/l;", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.globalnav.a */
/* loaded from: classes19.dex */
public final class C9254a {

    /* compiled from: GeoLocationConfigPrompt.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.globalnav.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC52075c f45448d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f45449e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f45450f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f45451g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC52075c enumC52075c, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
            this.f45448d = enumC52075c;
            this.f45449e = function1;
            this.f45450f = function0;
            this.f45451g = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m36343a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(369340715, i14, -1, "com.eg.shareduicomponents.globalnav.GeoLocationConfigPrompt.<anonymous> (GeoLocationConfigPrompt.kt:72)");
            }
            C9254a.m36338k(this.f45448d, this.f45449e, this.f45450f, this.f45451g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m36343a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m36334g(@NotNull final EnumC52075c textTheme, @NotNull final Function1<? super Boolean, Unit> onDismissClick, @NotNull final Function0<Unit> onEnableLocationClickCallBack, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(textTheme, "textTheme");
        Intrinsics.checkNotNullParameter(onDismissClick, "onDismissClick");
        Intrinsics.checkNotNullParameter(onEnableLocationClickCallBack, "onEnableLocationClickCallBack");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2100689328);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(textTheme) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEnableLocationClickCallBack) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2100689328, i15, -1, "com.eg.shareduicomponents.globalnav.GeoLocationConfigPrompt (GeoLocationConfigPrompt.kt:46)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C68042r.m213549l(tracking, m36342o("App.LS.City_location.Soft_prompt.Viewed", "App.LS.City_location.Soft_prompt.Viewed", vr0.f205001h));
            String strM223057b = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-845635788);
            int i16 = i15 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | (i16 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: s62.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9254a.m36335h(tracking, onDismissClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e("", (Function0) objMo12199O, strM223057b, null, null, null, false, C76975c.m241308e(369340715, true, new a(textTheme, onDismissClick, onEnableLocationClickCallBack, tracking), interfaceC3048aMo12172C, 54), 56, null);
            Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47149Po(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-845612272);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | (i16 == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: s62.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9254a.m36336i(tracking, onDismissClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273043a(modifierM6778d, null, (Function0) objMo12199O2, eVar, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 24576, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s62.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9254a.m36337j(textTheme, onDismissClick, onEnableLocationClickCallBack, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m36335h(InterfaceC74590v interfaceC74590v, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, m36342o("App.LS.City_location.Soft_prompt.Close.Clicked", "App.LS.City_location.Soft_prompt.Close.Clicked", vr0.f205000g));
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m36336i(InterfaceC74590v interfaceC74590v, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, m36342o("App.LS.City_location.Soft_prompt.Close.Clicked", "App.LS.City_location.Soft_prompt.Close.Clicked", vr0.f205000g));
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m36337j(EnumC52075c enumC52075c, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36334g(enumC52075c, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m36338k(@NotNull final EnumC52075c textTheme, @NotNull final Function1<? super Boolean, Unit> onDismissClick, @NotNull final Function0<Unit> onEnableLocationClickCallBack, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(textTheme, "textTheme");
        Intrinsics.checkNotNullParameter(onDismissClick, "onDismissClick");
        Intrinsics.checkNotNullParameter(onEnableLocationClickCallBack, "onEnableLocationClickCallBack");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1189788651);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(textTheme) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEnableLocationClickCallBack) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1189788651, i15, -1, "com.eg.shareduicomponents.globalnav.GeoLocationSheetContent (GeoLocationConfigPrompt.kt:101)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(companion2, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(companion2, c18518c.m48255S4(interfaceC3048aMo12172C, i16)), c18518c.m48255S4(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18399a0.m45666b(new AbstractC62206h.Remote(C71330i.m223057b(C9253R.string.geo_prompt_img_url, interfaceC3048aMo12172C, 0), false, null, false, 14, null), C3091s.m12877b(C3080h.m12843a(companion2, C2329e.m8720d(c18518c.m48247R4(interfaceC3048aMo12172C, i16))), C18526k.f60332a.m48611d(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), C2329e.m8720d(c18518c.m48247R4(interfaceC3048aMo12172C, i16)), false, 0L, 0L, 28, null), null, null, null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 0, 0, 8188);
            interfaceC3048aMo12172C.mo12244l();
            String strM223057b = C71330i.m223057b(C9253R.string.geolocation_prompt_heading, interfaceC3048aMo12172C, 0);
            AbstractC52077e.f fVar = AbstractC52077e.f.f208203b;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            C33519j.Companion companion4 = C33519j.INSTANCE;
            C18400a1.m45686b(strM223057b, fVar, modifierM7352o, null, false, null, C33519j.m99518h(companion4.m99525a()), 0, interfaceC3048aMo12172C, AbstractC52077e.f.f208212k << 3, 184);
            int i17 = i15;
            C18465v0.m46468a(C71330i.m223057b(C9253R.string.geolocation_prompt_subheading, interfaceC3048aMo12172C, 0), new AbstractC52073a.c(null, textTheme, companion4.m99525a(), null, 9, null), C2043r1.m7572g(C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0.8f), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.d.f340283b, null, C71330i.m223057b(C9253R.string.enable_location_btn_label, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(68908919);
            int i18 = i17 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i17 & 896) == 256) | (i18 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: s62.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9254a.m36339l(tracking, onEnableLocationClickCallBack, onDismissClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C1998d1.m7352o(companion2, 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, 0, 8);
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
            String strM223057b2 = C71330i.m223057b(C9253R.string.geolocation_not_now_btn_label, interfaceC3048aMo12172C, 0);
            Modifier modifierM7352o2 = C1998d1.m7352o(companion2, 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(68931781);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | (i18 == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: s62.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9254a.m36340m(tracking, onDismissClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O2, modifierM7352o2, null, strM223057b2, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s62.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9254a.m36341n(textTheme, onDismissClick, onEnableLocationClickCallBack, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m36339l(InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, m36342o("App.LS.City_location.Soft_prompt.Allow.Clicked", "App.LS.City_location.Soft_prompt.Allow.Clicked", vr0.f205000g));
        function0.invoke();
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m36340m(InterfaceC74590v interfaceC74590v, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, m36342o("App.LS.City_location.Soft_prompt.Deny.Clicked", "App.LS.City_location.Soft_prompt.Deny.Clicked", vr0.f205000g));
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m36341n(EnumC52075c enumC52075c, Function1 function1, Function0 function0, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m36338k(enumC52075c, function1, function0, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final ClientSideAnalytics m36342o(String str, String str2, vr0 vr0Var) {
        return new ClientSideAnalytics(str, str2, vr0Var);
    }
}
