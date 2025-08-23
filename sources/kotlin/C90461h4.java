package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import db3.C21573d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90461h4;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import sb3.EnumC68178c;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import za3.C87006f;

/* compiled from: PushNotificationsPermissionPrompt.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aG\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lkotlin/Function0;", "", "onAccept", "onDecline", "onClose", "onDismiss", "e", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "header", "description", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr1.h4, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90461h4 {

    /* compiled from: PushNotificationsPermissionPrompt.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.h4$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f345498d;

        /* renamed from: e */
        public final /* synthetic */ String f345499e;

        public a(String str, String str2) {
            this.f345498d = str;
            this.f345499e = str2;
        }

        /* renamed from: a */
        public final void m263746a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1536782216, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationCard.<anonymous> (PushNotificationsPermissionPrompt.kt:156)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            Modifier modifierM6778d = C1882e.m6778d(companion, c18516a.m47445b7(interfaceC3048a, i15), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM6778d, c18518c.m48112A5(interfaceC3048a, i16), 0.0f, 2, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            String str = this.f345498d;
            String str2 = this.f345499e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18399a0.m45666b(new AbstractC62206h.Local(C9130R.drawable.ic_launcher, false, 2, null), C2043r1.m7557A(C2043r1.m7574i(companion, c18518c.m48299Y1(interfaceC3048a, i16)), c18518c.m48299Y1(interfaceC3048a, i16)), null, null, EnumC62199a.f247572i, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8108);
            Modifier modifierM7350m2 = C1998d1.m7350m(C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), c18518c.m48112A5(interfaceC3048a, i16), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, c18518c.m48112A5(interfaceC3048a, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7350m2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2711a4.m10603b(str, null, c18516a.m47365Y6(interfaceC3048a, i15), new AbstractC52073a.c(null, null, 0, null, 15, null).mo163777b(interfaceC3048a, AbstractC52073a.c.f208127f), null, EnumC52076d.f208150g.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), C21573d.m63398a(), 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 130962);
            long jM47365Y6 = c18516a.m47365Y6(interfaceC3048a, i15);
            FontWeight fontWeight = EnumC52076d.f208148e.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String();
            AbstractC52073a.a aVar = new AbstractC52073a.a(null, null, 0, null, 15, null);
            int i17 = AbstractC52073a.a.f208125f;
            C2711a4.m10603b(str2, C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null), jM47365Y6, aVar.mo163777b(interfaceC3048a, i17), null, fontWeight, C21573d.m63398a(), 0L, null, null, new AbstractC52073a.a(null, null, 0, null, 15, null).mo163778c(interfaceC3048a, i17), 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129936);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m263746a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PushNotificationsPermissionPrompt.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xr1.h4$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f345500d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f345501e;

        public b(Function0<Unit> function0, Function0<Unit> function02) {
            this.f345500d = function0;
            this.f345501e = function02;
        }

        /* renamed from: i */
        public static final Unit m263749i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m263750k(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241675z(clearAndSetSemantics);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m263751h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(659591733, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.PushNotificationsPermissionPrompt.<anonymous> (PushNotificationsPermissionPrompt.kt:74)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 2, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            Function0<Unit> function0 = this.f345500d;
            Function0<Unit> function02 = this.f345501e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            interfaceC3048a.mo12271u(1936177823);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: xr1.i4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90461h4.b.m263749i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion, true, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(1936179415);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: xr1.j4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90461h4.b.m263750k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(C2043r1.m7568c(C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2), 0.6f), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18399a0.m45666b(new AbstractC62206h.Local(C9130R.drawable.locked_screen, false, 2, null), c2024l.mo7508d(companion, companion2.m12802e()), null, null, null, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247599j)), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a, 1769472, 0, 8092);
            C90461h4.m263741c(C3091s.m12877b(c2024l.mo7508d(companion, companion2.m12802e()), C18526k.f60332a.m48611d(interfaceC3048a, C18526k.f60333b).getElevation(), C2329e.m8720d(c18518c.m48115B0(interfaceC3048a, i15)), false, 0L, 0L, 28, null), C71330i.m223057b(C9130R.string.example_notification_card_header, interfaceC3048a, 0), C71330i.m223057b(C9130R.string.example_notification_card_description, interfaceC3048a, 0), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            C18400a1.m45686b(C71330i.m223057b(C9130R.string.push_permission_header, interfaceC3048a, 0), AbstractC52077e.g.f208213b, C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), null, false, null, null, 0, interfaceC3048a, AbstractC52077e.g.f208222k << 3, 248);
            C18465v0.m46468a(C71330i.m223057b(C9130R.string.push_permission_description, interfaceC3048a, 0), new AbstractC52073a.c(null, EnumC52075c.f208135f, C33519j.INSTANCE.m99525a(), null, 9, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(enumC82438h), null, C71330i.m223057b(C9130R.string.enable_notifications_button_text, interfaceC3048a, 0), false, false, false, null, 122, null), function0, C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48477u5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), null, interfaceC3048a, 0, 8);
            EGDSButtonKt.m45619h(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), function02, null, null, C71330i.m223057b(C9130R.string.decline_push_notifications_button_text, interfaceC3048a, 0), null, false, false, false, null, null, interfaceC3048a, 6, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m263751h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m263741c(Modifier modifier, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1223519531);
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
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1223519531, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationCard (PushNotificationsPermissionPrompt.kt:149)");
            }
            int i18 = ((i16 << 6) & 896) | 196662;
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46022l(false, false, modifier5, null, null, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(1536782216, true, new a(str, str2), interfaceC3048aMo12172C, 54), interfaceC3048a2, i18, 48, 2008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.g4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90461h4.m263742d(modifier3, str, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m263742d(Modifier modifier, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263741c(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m263743e(@NotNull final Function0<Unit> onAccept, @NotNull final Function0<Unit> onDecline, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(onDecline, "onDecline");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2029225914);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onAccept) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDecline) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2029225914, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.PushNotificationsPermissionPrompt (PushNotificationsPermissionPrompt.kt:66)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87006f.m273044b(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47149Po(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), null, onDismiss, new AbstractC7990d.f("", onClose, C71330i.m223057b(C9130R.string.icon_close, interfaceC3048aMo12172C, 0), null, null, null, false, C76975c.m241308e(659591733, true, new b(onAccept, onDecline), interfaceC3048aMo12172C, 54), 56, null), false, false, interfaceC3048a2, ((i15 >> 3) & 896) | 221184 | (AbstractC7990d.f.f41048q << 9), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.f4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90461h4.m263744f(onAccept, onDecline, onClose, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m263744f(Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263743e(function0, function02, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
