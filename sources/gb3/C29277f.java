package gb3;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54967p;
import nd3.C54956e0;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolbarContent.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u008c\u0001\u0010\u0013\u001a\u00020\u00072\u0017\u0010\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0002\b\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0002\b\f2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n¢\u0006\u0002\b\f2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001b\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "rating", "Lnd3/x;", "toolbarType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lnd3/x;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "navigationContent", "actions", "flexibleContent", "Ll2/h;", "startMargin", "endMargin", "b", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/a;II)V", "Lnd3/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnd3/x;Landroidx/compose/runtime/a;I)Lnd3/p;", "", "e", "(Lnd3/x;Landroidx/compose/runtime/a;I)Z", "d", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb3.f */
/* loaded from: classes7.dex */
public final class C29277f {

    /* compiled from: EGDSToolbarContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.f$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f108970d;

        /* renamed from: e */
        public final /* synthetic */ String f108971e;

        /* renamed from: f */
        public final /* synthetic */ Float f108972f;

        /* renamed from: g */
        public final /* synthetic */ EnumC54975x f108973g;

        /* renamed from: h */
        public final /* synthetic */ int f108974h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Float f14, EnumC54975x enumC54975x, int i14) {
            super(2);
            this.f108970d = str;
            this.f108971e = str2;
            this.f108972f = f14;
            this.f108973g = enumC54975x;
            this.f108974h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29277f.m87145a(this.f108970d, this.f108971e, this.f108972f, this.f108973g, interfaceC3048a, C53512x1.m167679a(this.f108974h | 1));
        }
    }

    /* compiled from: EGDSToolbarContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108975d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108976e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108977f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f108978g;

        /* renamed from: h */
        public final /* synthetic */ float f108979h;

        /* renamed from: i */
        public final /* synthetic */ float f108980i;

        /* renamed from: j */
        public final /* synthetic */ int f108981j;

        /* renamed from: k */
        public final /* synthetic */ int f108982k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function33, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function34, float f14, float f15, int i14, int i15) {
            super(2);
            this.f108975d = function3;
            this.f108976e = function32;
            this.f108977f = function33;
            this.f108978g = function34;
            this.f108979h = f14;
            this.f108980i = f15;
            this.f108981j = i14;
            this.f108982k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29277f.m87146b(this.f108975d, this.f108976e, this.f108977f, this.f108978g, this.f108979h, this.f108980i, interfaceC3048a, C53512x1.m167679a(this.f108981j | 1), this.f108982k);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static final void m87145a(String str, String str2, Float f14, @NotNull EnumC54975x toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1412829544);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(f14) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(toolbarType) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1412829544, i15, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarTitleArea (EGDSToolbarContent.kt:43)");
            }
            boolean zM87149e = m87149e(toolbarType, interfaceC3048aMo12172C, (i15 >> 9) & 14);
            if (str != null && str.length() != 0 && !zM87149e) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48177I6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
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
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 54);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C29278g.m87151b(str, interfaceC3048aMo12172C, i15 & 14);
                if (str2 != null) {
                    interfaceC3048aMo12172C.mo12271u(-327967936);
                    C29278g.m87150a(str2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (f14 != null) {
                    interfaceC3048aMo12172C.mo12271u(-327871743);
                    C18445n0.m46173d(f14.floatValue(), C3519q2.m15206a(companion, "toolbarRating"), null, false, C54956e0.m171047c(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 48, 12);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-327625727);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(str, str2, f14, toolbarType, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c9  */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87146b(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, float r31, float r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 1194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb3.C29277f.m87146b(kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.a, int, int):void");
    }

    @Deprecated
    @NotNull
    /* renamed from: c */
    public static final AbstractC54967p m87147c(@NotNull EnumC54975x toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(1352845582);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1352845582, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.buttonOverlayType (EGDSToolbarContent.kt:145)");
        }
        AbstractC54967p abstractC54967p = m87148d(toolbarType, interfaceC3048a, i14 & 14) ? AbstractC54967p.a.f217449e : AbstractC54967p.d.f217452e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC54967p;
    }

    @Deprecated
    /* renamed from: d */
    public static final boolean m87148d(@NotNull EnumC54975x toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(-1044796314);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1044796314, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.isNonOverlayToolBar (EGDSToolbarContent.kt:173)");
        }
        boolean z14 = toolbarType != EnumC54975x.f217500i;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @Deprecated
    /* renamed from: e */
    public static final boolean m87149e(@NotNull EnumC54975x toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(-655335867);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-655335867, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.isTransparentToolBar (EGDSToolbarContent.kt:159)");
        }
        boolean z14 = toolbarType == EnumC54975x.f217499h || toolbarType == EnumC54975x.f217500i;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}
