package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2773l2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.AbstractC68185j;

/* compiled from: EGDSLoadingSpinner.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a7\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/j;", "type", "", "visible", "", "contentDescription", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lsb3/j;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "b", "(Lsb3/j;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsb3/j;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "isSpinnerVisible", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.e0 */
/* loaded from: classes7.dex */
public final class C18422e0 {

    /* compiled from: EGDSLoadingSpinner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.e0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56643d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC68185j f56644e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56645f;

        /* renamed from: g */
        public final /* synthetic */ String f56646g;

        /* renamed from: h */
        public final /* synthetic */ int f56647h;

        /* renamed from: i */
        public final /* synthetic */ int f56648i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, AbstractC68185j abstractC68185j, boolean z14, String str, int i14, int i15) {
            super(2);
            this.f56643d = modifier;
            this.f56644e = abstractC68185j;
            this.f56645f = z14;
            this.f56646g = str;
            this.f56647h = i14;
            this.f56648i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18422e0.m45865a(this.f56643d, this.f56644e, this.f56645f, this.f56646g, interfaceC3048a, C53512x1.m167679a(this.f56647h | 1), this.f56648i);
        }
    }

    /* compiled from: EGDSLoadingSpinner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.e0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC68185j f56649d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56650e;

        /* renamed from: f */
        public final /* synthetic */ String f56651f;

        /* renamed from: g */
        public final /* synthetic */ int f56652g;

        /* renamed from: h */
        public final /* synthetic */ int f56653h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC68185j abstractC68185j, Modifier modifier, String str, int i14, int i15) {
            super(2);
            this.f56649d = abstractC68185j;
            this.f56650e = modifier;
            this.f56651f = str;
            this.f56652g = i14;
            this.f56653h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18422e0.m45866b(this.f56649d, this.f56650e, this.f56651f, interfaceC3048a, C53512x1.m167679a(this.f56652g | 1), this.f56653h);
        }
    }

    /* compiled from: EGDSLoadingSpinner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.e0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC68185j f56654d;

        /* renamed from: e */
        public final /* synthetic */ String f56655e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56656f;

        /* renamed from: g */
        public final /* synthetic */ int f56657g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC68185j abstractC68185j, String str, Modifier modifier, int i14) {
            super(2);
            this.f56654d = abstractC68185j;
            this.f56655e = str;
            this.f56656f = modifier;
            this.f56657g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18422e0.m45867c(this.f56654d, this.f56655e, this.f56656f, interfaceC3048a, C53512x1.m167679a(this.f56657g | 1));
        }
    }

    /* compiled from: EGDSLoadingSpinner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.e0$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56658d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.f56658d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f56658d);
            C77035t.m241666u0(semantics, "EGDSLoadingSpinner");
        }
    }

    @Deprecated
    /* renamed from: a */
    public static final void m45865a(Modifier modifier, AbstractC68185j abstractC68185j, boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1845380302);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC68185j) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                abstractC68185j = AbstractC68185j.c.f272777i;
            }
            if (i19 != 0) {
                str = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1845380302, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSLoadingSpinner (EGDSLoadingSpinner.kt:73)");
            }
            if (z14) {
                m45867c(abstractC68185j, str, modifier, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | ((i16 >> 6) & 112) | ((i16 << 6) & 896));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        AbstractC68185j abstractC68185j2 = abstractC68185j;
        String str2 = str;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(modifier2, abstractC68185j2, z14, str2, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m45866b(@NotNull AbstractC68185j type, Modifier modifier, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1192270672);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(type) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                str = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1192270672, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSLoadingSpinner (EGDSLoadingSpinner.kt:94)");
            }
            m45867c(type, str, modifier, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112) | ((i16 << 3) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        String str2 = str;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(type, modifier2, str2, i14, i15));
        }
    }

    /* renamed from: c */
    public static final void m45867c(AbstractC68185j abstractC68185j, String str, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1255060013);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC68185j) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1255060013, i15, -1, "com.expediagroup.egds.components.core.composables.LoadingSpinner (EGDSLoadingSpinner.kt:184)");
            }
            float fM223050a = C71327f.m223050a(abstractC68185j.getSpinnerSize(), interfaceC3048aMo12172C, 0);
            float fM223050a2 = C71327f.m223050a(abstractC68185j.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_BORDER_WIDTH java.lang.String(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1715457518);
            String strM223057b = str == null ? C71330i.m223057b(C18376R.string.loading_content_description, interfaceC3048aMo12172C, 0) : str;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1715452328);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(strM223057b);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifier, true, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-1715448127);
            if (abstractC68185j instanceof AbstractC68185j.b) {
                AbstractC68185j.b bVar = (AbstractC68185j.b) abstractC68185j;
                modifierM241497e = C1882e.m6778d(C3080h.m12843a(C3091s.m12877b(C2043r1.m7587v(modifierM241497e, C71327f.m223050a(bVar.m213957i(), interfaceC3048aMo12172C, 0)), C71327f.m223050a(bVar.m213955g(), interfaceC3048aMo12172C, 0), C2329e.m8723g(), false, 0L, 0L, 28, null), C2329e.m8723g()), bVar.m213954f(interfaceC3048aMo12172C, 0), null, 2, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            int i16 = i15 & 14;
            long jM213951d = abstractC68185j.m213951d(interfaceC3048aMo12172C, i16);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2773l2.m10965a(1.0f, C2043r1.m7587v(companion2, fM223050a), jM213951d, fM223050a2, 0L, 0, interfaceC3048aMo12172C, 6, 48);
            C2773l2.m10966b(C2043r1.m7587v(companion2, fM223050a), abstractC68185j.m213949b(interfaceC3048aMo12172C, i16), fM223050a2, 0L, 0, interfaceC3048aMo12172C, 0, 24);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(abstractC68185j, str, modifier, i14));
        }
    }
}
