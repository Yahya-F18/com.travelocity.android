package ej2;

import ai.TripCollaborationChatEntryPointQuery;
import android.content.Context;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2835x1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cj2.C8290c;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.TripCollaborationChatEntryPointRequestInput;
import md0.d50;
import md0.g50;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42759h;
import p396l2.C42774w;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66892f0;
import s72.C68036l;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripChatEntryButton.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u001a-\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lai/b$d;", "state", "Lcj2/c;", "intentLauncher", "", "d", "(Ln0/d3;Lcj2/c;Landroidx/compose/runtime/a;II)V", "Lai/b$n;", "vacInitializationParams", "", "k", "(Lai/b$n;)Ljava/lang/String;", "Lmd0/kq3;", "tripCollaborationChatEntryPointRequest", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "l", "(Lmd0/kq3;Lwz2/a;Luz2/f;Lvz2/e;)V", "", "loadingStartMillis", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ej2.g */
/* loaded from: classes2.dex */
public final class C24959g {

    /* compiled from: TripChatEntryButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.button.TripChatEntryButtonKt$TripChatEntryButton$1$1", m123675f = "TripChatEntryButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ej2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f89778d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Long> f89779e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Long> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f89779e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f89779e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f89778d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C24959g.m74117g(this.f89779e, Boxing.m123673e(System.currentTimeMillis()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripChatEntryButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ej2.g$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard f89780d;

        public b(TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard tripCollaborationChatEntryPointCard) {
            this.f89780d = tripCollaborationChatEntryPointCard;
        }

        /* renamed from: a */
        public final void m74124a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier.Companion companion;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1952908791, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.button.TripChatEntryButton.<anonymous>.<anonymous> (TripChatEntryButton.kt:121)");
            }
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(companion3, 0.0f, C42759h.m134762p(8), 1, null);
            TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard tripCollaborationChatEntryPointCard = this.f89780d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            float f14 = 40;
            C18399a0.m45666b(new AbstractC62206h.Remote("https://a.travel-assets.com/travel-assets-manager/romie/Romie-avatar.svg", false, null, false, 14, null), C3080h.m12843a(C1998d1.m7350m(C3519q2.m15206a(companion3, "SavedBadgeIcon"), C42759h.m134762p(16), 0.0f, 2, null), C2329e.m8723g()), null, new AbstractC62205g.SizeValue(C42759h.m134762p(f14), C42759h.m134762p(f14), null), EnumC62199a.f247575l, null, null, 0, false, null, null, null, null, interfaceC3048a, 24576, 0, 8164);
            Modifier modifierM7350m2 = C1998d1.m7350m(companion3, 0.0f, C42759h.m134762p(5), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7350m2);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String primary = tripCollaborationChatEntryPointCard.getPrimary();
            long jM134876f = C42774w.m134876f(18);
            C2835x1 c2835x1 = C2835x1.f15803a;
            int i15 = C2835x1.f15804b;
            C2711a4.m10603b(primary, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(c2835x1.m11305a(interfaceC3048a, i15).m11283i(), jM134876f, c2835x1.m11307c(interfaceC3048a, i15).getH5().m257823o(), (C7423y) null, (C7424z) null, c2835x1.m11307c(interfaceC3048a, i15).getH5().m257818j(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16777176, (DefaultConstructorMarker) null), interfaceC3048a, 0, 0, 65534);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            String secondary = tripCollaborationChatEntryPointCard.getSecondary();
            interfaceC3048a2.mo12271u(-359806924);
            if (secondary == null) {
                companion = companion3;
            } else {
                companion = companion3;
                C2711a4.m10603b(secondary, C1998d1.m7352o(companion3, 0.0f, C42759h.m134762p(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c2835x1.m11307c(interfaceC3048a2, i15).getSubtitle2(), interfaceC3048a, 48, 0, 65532);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), tripCollaborationChatEntryPointCard.getTrailingIcon().getToken()), EnumC59867a.f237977h, C1998d1.m7352o(C3519q2.m15206a(companion, "SavedBadgeIcon"), 0.0f, 0.0f, C42759h.m134762p(10), 0.0f, 11, null), null, Integer.valueOf(C2654u.m10476a(interfaceC3048a2, 0) ? C18515R.color.neutral__white : C18515R.color.neutral__black), interfaceC3048a2, 432, 8);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m74124a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m74114d(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<ai.TripCollaborationChatEntryPointQuery.Data>> r21, cj2.C8290c r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ej2.C24959g.m74114d(n0.d3, cj2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final InterfaceC53449i1 m74115e() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: f */
    public static final Long m74116f(InterfaceC53449i1<Long> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final void m74117g(InterfaceC53449i1<Long> interfaceC53449i1, Long l14) {
        interfaceC53449i1.setValue(l14);
    }

    /* renamed from: h */
    public static final Unit m74118h(InterfaceC74590v interfaceC74590v, TripCollaborationChatEntryPointQuery.TripCollaborationChatEntryPointCard tripCollaborationChatEntryPointCard, C8290c c8290c, Context context) {
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(tripCollaborationChatEntryPointCard.getAnalytics().getOnClientSideAnalytics().getLinkName(), tripCollaborationChatEntryPointCard.getAnalytics().getOnClientSideAnalytics().getReferrerId(), vr0.f205000g));
        c8290c.m33990d(context, m74121k(tripCollaborationChatEntryPointCard.getVacInitializationParams()));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m74119i(InterfaceC53426d3 interfaceC53426d3, C8290c c8290c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m74114d(interfaceC53426d3, c8290c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final String m74121k(TripCollaborationChatEntryPointQuery.VacInitializationParams vacInitializationParams) {
        TripCollaborationChatEntryPointQuery.ConversationAttribute conversationAttribute;
        TripCollaborationChatEntryPointQuery.OnVirtualAgentControlAttribute onVirtualAgentControlAttribute;
        Object next;
        List<TripCollaborationChatEntryPointQuery.ConversationAttribute> listM3191a = vacInitializationParams.m3191a();
        String value = null;
        if (listM3191a != null) {
            Iterator<T> it = listM3191a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((TripCollaborationChatEntryPointQuery.ConversationAttribute) next).getOnVirtualAgentControlAttribute().getKey(), "tripId")) {
                    break;
                }
            }
            conversationAttribute = (TripCollaborationChatEntryPointQuery.ConversationAttribute) next;
        } else {
            conversationAttribute = null;
        }
        g50 conversationType = vacInitializationParams.getConversationType();
        d50 conversationMode = vacInitializationParams.getConversationMode();
        if (conversationAttribute != null && (onVirtualAgentControlAttribute = conversationAttribute.getOnVirtualAgentControlAttribute()) != null) {
            value = onVirtualAgentControlAttribute.getValue();
        }
        String str = "https://www.expedia.com/mobile/deeplink/mpc?conversationType=" + conversationType + "&conversationMode=" + conversationMode + "&tripId=" + value;
        if (vacInitializationParams.getConversationId() != null) {
            str = str + "&conversationId=" + vacInitializationParams.getConversationId();
        }
        if (vacInitializationParams.getParticipantId() == null) {
            return str;
        }
        return str + "&participantId=" + vacInitializationParams.getParticipantId();
    }

    /* renamed from: l */
    public static final void m74122l(@NotNull TripCollaborationChatEntryPointRequestInput tripCollaborationChatEntryPointRequest, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripCollaborationChatEntryPointRequest, "tripCollaborationChatEntryPointRequest");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new TripCollaborationChatEntryPointQuery(C66892f0.m209689n().contextInput(), tripCollaborationChatEntryPointRequest), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: m */
    public static /* synthetic */ void m74123m(TripCollaborationChatEntryPointRequestInput tripCollaborationChatEntryPointRequestInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 4) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 8) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m74122l(tripCollaborationChatEntryPointRequestInput, enumC81214a, enumC76865f, abstractC78634e);
    }
}
