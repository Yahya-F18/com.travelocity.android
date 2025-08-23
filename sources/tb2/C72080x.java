package tb2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.C7888d1;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uq4;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import pc3.EnumC59868b;
import pd2.Action;
import pd2.LodgingCardLinkAction;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62965j;
import qr1.C62969n;
import qr1.C62970o;
import qr1.C62974s;
import rz2.C66903q;
import s72.C68032h;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: MessagingCardView.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u001aY\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\rH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001b\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\rH\u0001¢\u0006\u0004\b\u001d\u0010\u0018\u001a9\u0010\"\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r2\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010 H\u0003¢\u0006\u0004\b%\u0010&*\"\u0010'\"\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ltb2/e;", "messageResultData", "Lsb3/c;", "cardBorder", "Ll2/h;", "cardHorizontalSpacing", "Lsb3/b;", "cardBackground", "Lkotlin/Function1;", "Liz2/b;", "", "Lcom/eg/shareduicomponents/lodging/common/messagingcard/LinkActionClick;", "onLinkActionClick", "B", "(Landroidx/compose/ui/Modifier;Ltb2/e;Lsb3/c;FLsb3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "I", "(Ltb2/e;FLandroidx/compose/runtime/a;I)V", "Ltb2/z;", "title", "G", "(Ltb2/z;Landroidx/compose/runtime/a;I)V", "E", "(Ltb2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "isMainTitle", "L", "(Ltb2/z;ZLandroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "Ltb2/g;", "action", "", "testTag", "q", "(Ltb2/g;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "footer", "y", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "LinkActionClick", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tb2.x */
/* loaded from: classes19.dex */
public final class C72080x {

    /* compiled from: MessagingCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tb2.x$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingMessagingResultData f288962d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC35840b, Unit> f288963e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(LodgingMessagingResultData lodgingMessagingResultData, Function1<? super InterfaceC35840b, Unit> function1) {
            this.f288962d = lodgingMessagingResultData;
            this.f288963e = function1;
        }

        /* renamed from: a */
        public final void m224934a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-21849482, i14, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.Actions.<anonymous> (MessagingCardView.kt:199)");
            }
            C72080x.m224924q(this.f288962d.getPrimaryAction(), this.f288963e, "Messaging card primary action", interfaceC3048a, 384);
            C72080x.m224924q(this.f288962d.getSecondaryAction(), this.f288963e, "Messaging card secondary action", interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m224934a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MessagingCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tb2.x$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingMessagingResultData f288964d;

        /* renamed from: e */
        public final /* synthetic */ float f288965e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC35840b, Unit> f288966f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(LodgingMessagingResultData lodgingMessagingResultData, float f14, Function1<? super InterfaceC35840b, Unit> function1) {
            this.f288964d = lodgingMessagingResultData;
            this.f288965e = f14;
            this.f288966f = function1;
        }

        /* renamed from: a */
        public final void m224935a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(888970891, i14, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.MessagingCard.<anonymous> (MessagingCardView.kt:64)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7569d(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 1, null), C7888d1.m32379o(interfaceC3048a, 0));
            LodgingMessagingResultData lodgingMessagingResultData = this.f288964d;
            float f14 = this.f288965e;
            Function1<InterfaceC35840b, Unit> function1 = this.f288966f;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7569d);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i15 = C62970o.f251191d;
            int i16 = C62959d.f251130g;
            int i17 = C62965j.f251167c;
            C72080x.m224899I(lodgingMessagingResultData, f14, interfaceC3048a, i16 | i15 | i17);
            C72080x.m224895E(lodgingMessagingResultData, function1, interfaceC3048a, i15 | i16 | i17);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m224935a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m224891A(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224932y(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m224892B(androidx.compose.p019ui.Modifier r18, final tb2.LodgingMessagingResultData r19, sb3.EnumC68178c r20, float r21, sb3.EnumC68177b r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super iz2.InterfaceC35840b, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tb2.C72080x.m224892B(androidx.compose.ui.Modifier, tb2.e, sb3.c, float, sb3.b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m224893C(Modifier modifier, LodgingMessagingResultData lodgingMessagingResultData, EnumC68178c enumC68178c, float f14, EnumC68177b enumC68177b, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m224892B(modifier, lodgingMessagingResultData, enumC68178c, f14, enumC68177b, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m224894D(Modifier modifier, LodgingMessagingResultData lodgingMessagingResultData, EnumC68178c enumC68178c, float f14, EnumC68177b enumC68177b, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m224892B(modifier, lodgingMessagingResultData, enumC68178c, f14, enumC68177b, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m224895E(final LodgingMessagingResultData lodgingMessagingResultData, final Function1<? super InterfaceC35840b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(906197544);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingMessagingResultData) : interfaceC3048aMo12172C.mo12203Q(lodgingMessagingResultData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(906197544, i15, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.MessagingDetailsColumn (MessagingCardView.kt:138)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C42759h c42759hM134760k = C42759h.m134760k(c18518c.m48461s5(interfaceC3048aMo12172C, i16));
            c42759hM134760k.m134769v();
            if (!lodgingMessagingResultData.m224882g()) {
                c42759hM134760k = null;
            }
            interfaceC3048aMo12172C.mo12271u(-465115764);
            float fM48163H0 = c42759hM134760k == null ? c18518c.m48163H0(interfaceC3048aMo12172C, i16) : c42759hM134760k.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            float fM48163H02 = c18518c.m48163H0(interfaceC3048aMo12172C, i16);
            float fM48163H03 = c18518c.m48163H0(interfaceC3048aMo12172C, i16);
            C42759h c42759hM134760k2 = C42759h.m134760k(c18518c.m48461s5(interfaceC3048aMo12172C, i16));
            c42759hM134760k2.m134769v();
            C42759h c42759h = lodgingMessagingResultData.m224881f() ? c42759hM134760k2 : null;
            interfaceC3048aMo12172C.mo12271u(-465108532);
            float fM48163H04 = c42759h == null ? c18518c.m48163H0(interfaceC3048aMo12172C, i16) : c42759h.m134769v();
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7351n = C1998d1.m7351n(companion, fM48163H0, fM48163H03, fM48163H02, fM48163H04);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            MessagingResultTitle title = lodgingMessagingResultData.getTitle();
            int i17 = C62970o.f251191d;
            int i18 = C62959d.f251130g;
            int i19 = C62965j.f251167c;
            m224902L(title, true, interfaceC3048aMo12172C, i17 | i18 | i19 | 48);
            m224902L(lodgingMessagingResultData.getSubtitle(), false, interfaceC3048aMo12172C, i17 | i18 | i19 | 48);
            m224929v(lodgingMessagingResultData, function1, interfaceC3048aMo12172C, i18 | i17 | i19 | (i15 & 14) | (i15 & 112));
            m224932y(lodgingMessagingResultData.getFooterText(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tb2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72080x.m224896F(lodgingMessagingResultData, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m224896F(LodgingMessagingResultData lodgingMessagingResultData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224895E(lodgingMessagingResultData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m224897G(final MessagingResultTitle messagingResultTitle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2058039795);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(messagingResultTitle) : interfaceC3048aMo12172C.mo12203Q(messagingResultTitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2058039795, i15, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.MessagingGraphic (MessagingCardView.kt:110)");
            }
            C62959d icon = messagingResultTitle.getIcon();
            interfaceC3048aMo12172C.mo12271u(746649166);
            if (icon == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else if (icon.getSpotLight() == null) {
                interfaceC3048aMo12172C.mo12271u(-1662624323);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C62963h.m195963d(null, icon, null, null, "Messaging card graphic icon", null, interfaceC3048a2, (C62959d.f251130g << 3) | 24576, 45);
                interfaceC3048a2.mo12262r();
                Unit unit = Unit.f159932a;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(-1662519822);
                Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048a2, 48, 0);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    EnumC59868b enumC59868bM213510a = C68032h.m213510a(icon.getSpotLight());
                    if (enumC59868bM213510a == null) {
                        enumC59868bM213510a = EnumC59868b.f237987i;
                    }
                    EnumC59868b enumC59868b = enumC59868bM213510a;
                    String contentDescription = icon.getContentDescription();
                    if (contentDescription == null) {
                        contentDescription = "";
                    }
                    C18472z.m46563a(iIntValue, C3519q2.m15206a(Modifier.INSTANCE, "Messaging card graphic spotlight icon"), true, enumC59868b, contentDescription, interfaceC3048a2, 432, 0);
                    interfaceC3048a2 = interfaceC3048a2;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            C62970o mark = messagingResultTitle.getMark();
            interfaceC3048a2.mo12271u(746669620);
            if (mark != null) {
                C62974s.m195993d(null, mark, null, false, "Messaging card graphic mark", null, interfaceC3048a2, (C62970o.f251191d << 3) | 27648, 37);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            C62965j illustration = messagingResultTitle.getIllustration();
            if (illustration != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C62969n.m195982d(null, illustration, 0.0f, "Messaging card graphic illustration", null, interfaceC3048a3, (C62965j.f251167c << 3) | 3072, 21);
                interfaceC3048a2 = interfaceC3048a3;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tb2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72080x.m224898H(messagingResultTitle, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m224898H(MessagingResultTitle messagingResultTitle, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224897G(messagingResultTitle, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m224899I(final LodgingMessagingResultData lodgingMessagingResultData, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-766259249);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingMessagingResultData) : interfaceC3048aMo12172C.mo12203Q(lodgingMessagingResultData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-766259249, i15, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.MessagingGraphicColumn (MessagingCardView.kt:85)");
            }
            if (!lodgingMessagingResultData.m224882g()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tb2.t
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C72080x.m224900J(lodgingMessagingResultData, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            boolean z14 = false;
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7351n(companion, c18518c.m48163H0(interfaceC3048aMo12172C, i16), c18518c.m48163H0(interfaceC3048aMo12172C, i16), f14, c18518c.m48163H0(interfaceC3048aMo12172C, i16)), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            MessagingResultTitle title = lodgingMessagingResultData.getTitle();
            if (title != null && title.m224940e()) {
                interfaceC3048aMo12172C.mo12271u(-1185714051);
                m224897G(lodgingMessagingResultData.getTitle(), interfaceC3048aMo12172C, C62970o.f251191d | C62959d.f251130g | C62965j.f251167c);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                MessagingResultTitle subtitle = lodgingMessagingResultData.getSubtitle();
                if (subtitle != null && subtitle.m224940e()) {
                    z14 = true;
                }
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-1185589958);
                    m224897G(lodgingMessagingResultData.getSubtitle(), interfaceC3048aMo12172C, C62970o.f251191d | C62959d.f251130g | C62965j.f251167c);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1185524610);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: tb2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72080x.m224901K(lodgingMessagingResultData, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m224900J(LodgingMessagingResultData lodgingMessagingResultData, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224899I(lodgingMessagingResultData, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m224901K(LodgingMessagingResultData lodgingMessagingResultData, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224899I(lodgingMessagingResultData, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m224902L(final MessagingResultTitle messagingResultTitle, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2033826911);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(messagingResultTitle) : interfaceC3048aMo12172C.mo12203Q(messagingResultTitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) != 18 || !interfaceC3048aMo12172C.mo12229d()) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2033826911, i15, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.MessagingTitle (MessagingCardView.kt:169)");
            }
            if (messagingResultTitle != null) {
                String text = messagingResultTitle.getText();
                if (!(text == null || text.length() == 0)) {
                    interfaceC3048aMo12172C.mo12271u(956404085);
                    float fM134762p = z14 ? C42759h.m134762p(0) : C18518c.f60317a.m48163H0(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, fM134762p, 7, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    C18465v0.m46468a(messagingResultTitle.getText(), new AbstractC52073a.c(z14 ? EnumC52076d.f208150g : EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(companion, z14 ? "Messaging card title" : "Messaging card subtitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tb2.j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C72080x.m224903M(messagingResultTitle, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        interfaceC3048aMo12172C.mo12256p();
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: tb2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72080x.m224904N(messagingResultTitle, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m224903M(MessagingResultTitle messagingResultTitle, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224902L(messagingResultTitle, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m224904N(MessagingResultTitle messagingResultTitle, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224902L(messagingResultTitle, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m224924q(final MessagingAction messagingAction, final Function1<? super InterfaceC35840b, Unit> function1, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LodgingCardLinkAction lodgingCardLinkActionM224883a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1458170202);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(messagingAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1458170202, i15, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.ActionLink (MessagingCardView.kt:218)");
            }
            if (messagingAction == null || (lodgingCardLinkActionM224883a = C72062f.m224883a(messagingAction)) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tb2.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C72080x.m224925r(messagingAction, function1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final Action action = lodgingCardLinkActionM224883a.getAction();
            if (action == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: tb2.o
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C72080x.m224926s(messagingAction, function1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String strValueOf = String.valueOf(lodgingCardLinkActionM224883a.getText());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48163H0(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), str);
            AbstractC72106j.c cVar = new AbstractC72106j.c(strValueOf, EnumC72105i.f289076g, false, false, 0.0f, 0, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(-2104507382);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(action);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tb2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72080x.m224927t(messagingAction, function1, action, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: tb2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72080x.m224928u(messagingAction, function1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m224925r(MessagingAction messagingAction, Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224924q(messagingAction, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m224926s(MessagingAction messagingAction, Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224924q(messagingAction, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m224927t(MessagingAction messagingAction, Function1 function1, Action action, InterfaceC74590v interfaceC74590v) {
        String referrerId = messagingAction.getReferrerId();
        if (referrerId != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, null, null, null, 14, null);
        }
        InterfaceC35840b.Companion companion = InterfaceC35840b.INSTANCE;
        HttpURI httpURI = new HttpURI(action.getResource());
        uq4 target = action.getTarget();
        String strName = target != null ? target.name() : null;
        if (strName == null) {
            strName = "";
        }
        function1.invoke(companion.m107156a(httpURI, strName));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m224928u(MessagingAction messagingAction, Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224924q(messagingAction, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m224929v(@NotNull final LodgingMessagingResultData messageResultData, @NotNull final Function1<? super InterfaceC35840b, Unit> onLinkActionClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(messageResultData, "messageResultData");
        Intrinsics.checkNotNullParameter(onLinkActionClick, "onLinkActionClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1623580229);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(messageResultData) : interfaceC3048aMo12172C.mo12203Q(messageResultData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkActionClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1623580229, i15, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.Actions (MessagingCardView.kt:190)");
            }
            if (!messageResultData.m224881f()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tb2.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C72080x.m224930w(messageResultData, onLinkActionClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C2008g c2008g = C2008g.f10113a;
            C1997d0.m7318a(null, c2008g.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), c2008g.m7421b(), 2, 0, null, C76975c.m241308e(-21849482, true, new a(messageResultData, onLinkActionClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1576320, 49);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: tb2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72080x.m224931x(messageResultData, onLinkActionClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m224930w(LodgingMessagingResultData lodgingMessagingResultData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224929v(lodgingMessagingResultData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m224931x(LodgingMessagingResultData lodgingMessagingResultData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224929v(lodgingMessagingResultData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m224932y(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-987985591);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-987985591, i15, -1, "com.eg.shareduicomponents.lodging.common.messagingcard.FooterText (MessagingCardView.kt:251)");
            }
            if (str == null || str.length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tb2.w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C72080x.m224933z(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "Messaging card footer"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: tb2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72080x.m224891A(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m224933z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m224932y(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
