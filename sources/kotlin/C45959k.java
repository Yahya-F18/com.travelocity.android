package kotlin;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.IdentityImageGallery;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71326e;
import p658v0.C76975c;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68180e;
import x03.EnumC81298g3;
import x03.EnumC81379x;
import z13.C86525c;

/* compiled from: ImageGallery.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\t\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n\u001a'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/h2;", "", "brandLogoAccessibilityEnabled", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/h2;ZLandroidx/compose/runtime/a;I)V", "", "", "resourceIdList", "d", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "context", "Lo03/h2$a;", "brandLogoLockup", "b", "(Landroid/content/Context;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "", "token", "e", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.k */
/* loaded from: classes3.dex */
public final class C45959k {

    /* compiled from: ImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.k$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Integer> f184587d;

        /* renamed from: e */
        public final /* synthetic */ int f184588e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Integer> list, int i14) {
            super(2);
            this.f184587d = list;
            this.f184588e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45959k.m144740a(this.f184587d, interfaceC3048a, C53512x1.m167679a(this.f184588e | 1));
        }
    }

    /* compiled from: ImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.k$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f184589d;

        /* renamed from: e */
        public final /* synthetic */ List<IdentityImageGallery.BrandLogoLockup> f184590e;

        /* renamed from: f */
        public final /* synthetic */ int f184591f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, List<IdentityImageGallery.BrandLogoLockup> list, int i14) {
            super(2);
            this.f184589d = context;
            this.f184590e = list;
            this.f184591f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45959k.m144741b(this.f184589d, this.f184590e, interfaceC3048a, C53512x1.m167679a(this.f184591f | 1));
        }
    }

    /* compiled from: ImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.k$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityImageGallery f184592d;

        /* renamed from: e */
        public final /* synthetic */ boolean f184593e;

        /* renamed from: f */
        public final /* synthetic */ int f184594f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(IdentityImageGallery identityImageGallery, boolean z14, int i14) {
            super(2);
            this.f184592d = identityImageGallery;
            this.f184593e = z14;
            this.f184594f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45959k.m144742c(this.f184592d, this.f184593e, interfaceC3048a, C53512x1.m167679a(this.f184594f | 1));
        }
    }

    /* compiled from: ImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.k$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityImageGallery f184595d;

        /* renamed from: e */
        public final /* synthetic */ boolean f184596e;

        /* renamed from: f */
        public final /* synthetic */ int f184597f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(IdentityImageGallery identityImageGallery, boolean z14, int i14) {
            super(2);
            this.f184595d = identityImageGallery;
            this.f184596e = z14;
            this.f184597f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45959k.m144742c(this.f184595d, this.f184596e, interfaceC3048a, C53512x1.m167679a(this.f184597f | 1));
        }
    }

    /* compiled from: ImageGallery.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: m13.k$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Integer> f184598d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<Integer> list) {
            super(2);
            this.f184598d = list;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(847797740, i14, -1, "com.eg.universal_login.ui.common.component.creation.VerticalImageGallery.<anonymous> (ImageGallery.kt:63)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48152F5(interfaceC3048a, i15), C42759h.m134762p(c18518c.m48477u5(interfaceC3048a, i15) * 2));
            List<Integer> list = this.f184598d;
            interfaceC3048a.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7349l);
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
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12197N(565112967);
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                Integer num = (Integer) obj;
                interfaceC3048a.mo12197N(150841438);
                if (num == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a.mo12197N(358151841);
                    if (i16 > 0) {
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12221Z();
                    interfaceC3048a2 = interfaceC3048a;
                    ImageKt.m6659a(C71326e.m223049c(num.intValue(), interfaceC3048a, 0), null, C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48309Z4(interfaceC3048a, C18518c.f60318b)), null, InterfaceC3323l.INSTANCE.m14105c(), 0.0f, null, interfaceC3048a2, 24632, 104);
                }
                interfaceC3048a2.mo12221Z();
                i16 = i17;
                interfaceC3048a = interfaceC3048a2;
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12221Z();
            interfaceC3048a3.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ImageGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.k$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Integer> f184599d;

        /* renamed from: e */
        public final /* synthetic */ int f184600e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<Integer> list, int i14) {
            super(2);
            this.f184599d = list;
            this.f184600e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45959k.m144743d(this.f184599d, interfaceC3048a, C53512x1.m167679a(this.f184600e | 1));
        }
    }

    /* renamed from: a */
    public static final void m144740a(@NotNull List<Integer> resourceIdList, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(resourceIdList, "resourceIdList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(15535853);
        if (C3049b.m12463J()) {
            C3049b.m12472S(15535853, i14, -1, "com.eg.universal_login.ui.common.component.creation.HorizontalImageGallery (ImageGallery.kt:89)");
        }
        interfaceC3048aMo12172C.mo12197N(693286680);
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(companion);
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
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12197N(1954012053);
        int i15 = 0;
        for (Object obj : resourceIdList) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            Integer num = (Integer) obj;
            interfaceC3048aMo12172C.mo12197N(-725691936);
            if (num != null) {
                interfaceC3048aMo12172C.mo12197N(-1557619049);
                if (i15 > 0) {
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12221Z();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, num.toString());
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C18430g0.m45932a(num.intValue(), C2043r1.m7559C(C2043r1.m7576k(modifierM15206a, 0.0f, c18518c.m48223O4(interfaceC3048aMo12172C, i17), 1, null), 0.0f, c18518c.m48127C4(interfaceC3048aMo12172C, i17), 1, null), null, interfaceC3048aMo12172C, 0, 4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            i15 = i16;
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(resourceIdList, i14));
        }
    }

    /* renamed from: b */
    public static final void m144741b(@NotNull Context context, List<IdentityImageGallery.BrandLogoLockup> list, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(245338896);
        if (C3049b.m12463J()) {
            C3049b.m12472S(245338896, i14, -1, "com.eg.universal_login.ui.common.component.creation.HorizontalImageGalleryWithBrandLogo (ImageGallery.kt:112)");
        }
        interfaceC3048aMo12172C.mo12197N(693286680);
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(companion);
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
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12197N(-1268454901);
        if (list != null) {
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                IdentityImageGallery.BrandLogoLockup brandLogoLockup = (IdentityImageGallery.BrandLogoLockup) obj;
                interfaceC3048aMo12172C.mo12197N(-1490736551);
                Integer numM144744e = m144744e(context, brandLogoLockup.getMark().getId());
                interfaceC3048aMo12172C.mo12197N(-1490736455);
                if (i15 > 0) {
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12221Z();
                interfaceC3048aMo12172C.mo12197N(-1490736351);
                if (numM144744e != null && numM144744e.intValue() != 0) {
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, brandLogoLockup.getMark().getDescription());
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    C18430g0.m45932a(numM144744e.intValue(), C2043r1.m7559C(C2043r1.m7576k(modifierM15206a, 0.0f, c18518c.m48223O4(interfaceC3048aMo12172C, i17), 1, null), 0.0f, c18518c.m48127C4(interfaceC3048aMo12172C, i17), 1, null), brandLogoLockup.getMark().getDescription(), interfaceC3048aMo12172C, 0, 0);
                }
                interfaceC3048aMo12172C.mo12221Z();
                interfaceC3048aMo12172C.mo12221Z();
                i15 = i16;
            }
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(context, list, i14));
        }
    }

    /* renamed from: c */
    public static final void m144742c(@NotNull IdentityImageGallery identityImageGallery, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(identityImageGallery, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1187264045);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1187264045, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToImageGallery (ImageGallery.kt:31)");
        }
        if (identityImageGallery.m176438b().isEmpty()) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new c(identityImageGallery, z14, i14));
                return;
            }
            return;
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        List<EnumC81379x> listM176438b = identityImageGallery.m176438b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM176438b.iterator();
        while (it.hasNext()) {
            Integer numM144744e = m144744e(context, ((EnumC81379x) it.next()).getRawValue());
            Integer numValueOf = null;
            if (numM144744e != null && (iIntValue = numM144744e.intValue()) != 0) {
                numValueOf = Integer.valueOf(iIntValue);
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        if (identityImageGallery.getPlacement() == EnumC81298g3.f335777g) {
            interfaceC3048aMo12172C.mo12197N(405646074);
            if (z14) {
                interfaceC3048aMo12172C.mo12197N(405646119);
                m144741b(context, identityImageGallery.m176437a(), interfaceC3048aMo12172C, 72);
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                interfaceC3048aMo12172C.mo12197N(405646210);
                m144740a(arrayList, interfaceC3048aMo12172C, 8);
                interfaceC3048aMo12172C.mo12221Z();
            }
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            interfaceC3048aMo12172C.mo12197N(405646284);
            m144743d(arrayList, interfaceC3048aMo12172C, 8);
            interfaceC3048aMo12172C.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new d(identityImageGallery, z14, i14));
        }
    }

    /* renamed from: d */
    public static final void m144743d(@NotNull List<Integer> resourceIdList, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(resourceIdList, "resourceIdList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1466577189);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1466577189, i14, -1, "com.eg.universal_login.ui.common.component.creation.VerticalImageGallery (ImageGallery.kt:53)");
        }
        C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241305b(interfaceC3048aMo12172C, 847797740, true, new e(resourceIdList))), EnumC68177b.f272714f, null, null, null, false, false, 124, null), C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(resourceIdList, i14));
        }
    }

    /* renamed from: e */
    public static final Integer m144744e(@NotNull Context context, @NotNull String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        String lowerCase = token.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return C86525c.m271540a(context, CarConstants.KEY_MARK + lowerCase);
    }
}
