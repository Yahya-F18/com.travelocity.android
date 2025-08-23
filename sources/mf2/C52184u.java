package mf2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bb3.C6305f;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc2.C36490a;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.m32;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import mf2.C52184u;
import nf2.C55047a;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;
import p556qy.CancellationPolicyInfoQuery;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import rz2.C66903q;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sf3.C68656b;
import sf3.C68659e;
import sf3.C68661g;
import sf3.CircleParameters;
import sf3.LineParameters;
import sf3.StrokeParameters;
import sy.CancellationPolicyInfoFragment;
import sy.LodgingDetailedTimeline;
import sy.LodgingPolicy;
import sy.LodgingStepIndicator;
import sy.MessageSections;
import sy.SecondaryInfo;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: CancellationPolicyTimeline.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aI\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010!\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0003¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010%\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0003¢\u0006\u0004\b%\u0010$\u001a\u001f\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b*\u0010+\u001a'\u0010-\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\u0006\u0010,\u001a\u00020(H\u0003¢\u0006\u0004\b-\u0010.\u001a\u001d\u0010/\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0003¢\u0006\u0004\b/\u0010$\u001a/\u00105\u001a\u00020\u00062\u0006\u00100\u001a\u00020(2\u0006\u00101\u001a\u00020(2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0004H\u0003¢\u0006\u0004\b5\u00106\u001a\u0019\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\u0003\u001a\u000207H\u0003¢\u0006\u0004\b9\u0010:\u001a\u0017\u0010<\u001a\u00020;2\u0006\u0010\u0003\u001a\u000207H\u0003¢\u0006\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lqy/d$c;", "state", "", "analyticsPayload", "", "z", "(Ln0/d3;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lsy/v1;", "cancellationPolicyInfoFragment", "A", "(Lsy/v1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lsy/r5;", "lodgingDetailedTimeline", "x", "(Landroidx/compose/ui/Modifier;Lsy/r5;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "title", "", "Lsy/r5$d;", "lodgingDetailedTimelines", "analyticsData", "footerMessage", "t", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "titleText", "E", "(Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "Lsy/r7;", "activeLodgingPolicy", "N", "(Ljava/util/List;Ln0/i1;Landroidx/compose/runtime/a;I)V", "U", "(Ln0/i1;Landroidx/compose/runtime/a;I)V", "R", "Lsy/b9$a;", "stepper", "", "isLastIndex", "W", "(Lsy/b9$a;ZLandroidx/compose/runtime/a;I)V", "isLastNode", "L", "(Landroidx/compose/ui/Modifier;Lsy/b9$a;ZLandroidx/compose/runtime/a;I)V", "J", "firstMessageSection", "lastMessageSection", "Lsy/q9$a;", "messageSection", "contentDescriptionValue", "H", "(ZZLsy/q9$a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lmd0/m32;", "Lsf3/f;", "d0", "(Lmd0/m32;Landroidx/compose/runtime/a;I)Lsf3/f;", "Lsf3/a;", "c0", "(Lmd0/m32;Landroidx/compose/runtime/a;I)Lsf3/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mf2.u */
/* loaded from: classes19.dex */
public final class C52184u {

    /* compiled from: CancellationPolicyTimeline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf2.u$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<LodgingPolicy> f208862d;

        public a(InterfaceC53449i1<LodgingPolicy> interfaceC53449i1) {
            this.f208862d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m164183a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2141761620, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.CancellationPolicyTimeline.<anonymous>.<anonymous> (CancellationPolicyTimeline.kt:249)");
            }
            C52184u.m164147U(this.f208862d, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m164183a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CancellationPolicyTimeline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mf2.u$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f208863d;

        /* renamed from: e */
        public final /* synthetic */ float f208864e;

        /* renamed from: f */
        public final /* synthetic */ String f208865f;

        /* renamed from: g */
        public final /* synthetic */ MessageSections.MessageSection f208866g;

        public b(float f14, float f15, String str, MessageSections.MessageSection messageSection) {
            this.f208863d = f14;
            this.f208864e = f15;
            this.f208865f = str;
            this.f208866g = messageSection;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m164185h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, 3.0f);
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m164186g(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1639364102, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.MessageSectionCardContent.<anonymous> (CancellationPolicyTimeline.kt:468)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, this.f208863d, 0.0f, this.f208864e, 5, null);
            interfaceC3048a.mo12271u(-876697188);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f208865f);
            final String str = this.f208865f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: mf2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52184u.b.m164185h(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
            MessageSections.MessageSection messageSection = this.f208866g;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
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
            String text = messageSection.getPrimaryInfo().getPrimaryInfo().getHeading().getText();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            C18465v0.m46468a(text, new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 60);
            String text2 = messageSection.getPrimaryInfo().getPrimaryInfo().getSubheading().getText();
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d, null, 0, null, 14, null);
            int i15 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(text2, dVar, null, 0, 0, null, interfaceC3048a, i15 << 3, 60);
            interfaceC3048a.mo12244l();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048a, i16), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            SecondaryInfo.Title title = messageSection.getSecondaryInfo().getSecondaryInfo().getTitle();
            interfaceC3048a.mo12271u(99376394);
            if (title == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C18465v0.m46468a(title.getText(), new AbstractC52073a.d(enumC52076d, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a, i16), 7, null), 0, 0, null, interfaceC3048a2, i15 << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(99392052);
            List<String> listM221703a = messageSection.getSecondaryInfo().getSecondaryInfo().m221703a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM221703a, 10));
            Iterator<T> it = listM221703a.iterator();
            while (it.hasNext()) {
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 60);
                arrayList.add(Unit.f159932a);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164186g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CancellationPolicyTimeline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf2.u$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f208867d;

        /* renamed from: e */
        public final /* synthetic */ List<MessageSections.MessageSection> f208868e;

        /* renamed from: f */
        public final /* synthetic */ MessageSections.MessageSection f208869f;

        /* renamed from: g */
        public final /* synthetic */ List<Object> f208870g;

        public c(int i14, List<MessageSections.MessageSection> list, MessageSections.MessageSection messageSection, List<? extends Object> list2) {
            this.f208867d = i14;
            this.f208868e = list;
            this.f208869f = messageSection;
            this.f208870g = list2;
        }

        /* renamed from: a */
        public final void m164187a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1108138563, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.MessageSections.<anonymous>.<anonymous> (CancellationPolicyTimeline.kt:443)");
            }
            int i15 = this.f208867d;
            C52184u.m164134H(i15 == 0, i15 == C41063f.m123529p(this.f208868e), this.f208869f, CollectionsKt.m123302E0(this.f208870g, null, null, null, 0, null, null, 63, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m164187a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CancellationPolicyTimeline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mf2.u$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<LodgingPolicy> f208871d;

        public d(InterfaceC53449i1<LodgingPolicy> interfaceC53449i1) {
            this.f208871d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m164188a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1147074157, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.TimelineContent.<anonymous> (CancellationPolicyTimeline.kt:322)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
            C2008g c2008g = C2008g.f10113a;
            float fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C2008g.m mVarM7436q = c2008g.m7436q(fM48461s5, companion.m12809l());
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            InterfaceC53449i1<LodgingPolicy> interfaceC53449i1 = this.f208871d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, bVarM12808k, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C52184u.m164144R(interfaceC53449i1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164188a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CancellationPolicyTimeline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf2.u$e */
    public static final class e implements Function4<InterfaceC2021k, Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingStepIndicator.Stepper f208872d;

        /* renamed from: e */
        public final /* synthetic */ boolean f208873e;

        public e(LodgingStepIndicator.Stepper stepper, boolean z14) {
            this.f208872d = stepper;
            this.f208873e = z14;
        }

        /* renamed from: a */
        public final void m164189a(InterfaceC2021k EGDSTeamTimelineNode, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSTeamTimelineNode, "$this$EGDSTeamTimelineNode");
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i14 & 48) == 0) {
                i14 |= interfaceC3048a.mo12268t(modifier) ? 32 : 16;
            }
            if ((i14 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-932089472, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.TimelineNode.<anonymous> (CancellationPolicyTimeline.kt:386)");
            }
            C52184u.m164138L(modifier, this.f208872d, this.f208873e, interfaceC3048a, (i14 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m164189a(interfaceC2021k, modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CancellationPolicyTimeline.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf2.u$f */
    public /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f208874a;

        static {
            int[] iArr = new int[m32.values().length];
            try {
                iArr[m32.f195477g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m32.f195478h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m32.f195479i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m32.f195480j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f208874a = iArr;
        }
    }

    /* renamed from: A */
    public static final void m164127A(final CancellationPolicyInfoFragment cancellationPolicyInfoFragment, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(481038819);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(cancellationPolicyInfoFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                str = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(481038819, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.CancellationPolicyTimelineWithDivider (CancellationPolicyTimeline.kt:135)");
            }
            if (cancellationPolicyInfoFragment != null) {
                LodgingDetailedTimeline lodgingDetailedTimeline = cancellationPolicyInfoFragment.getPolicyContent().getLodgingDetailedTimeline();
                if (lodgingDetailedTimeline.m221735b().isEmpty()) {
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C52184u.m164129C(cancellationPolicyInfoFragment, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                String text = cancellationPolicyInfoFragment.getTitle().getOnEGDSStylizedText().getText();
                LodgingDetailedTimeline.FooterMessage footerMessage = lodgingDetailedTimeline.getFooterMessage();
                String value = (footerMessage == null || (lodgingEnrichedMessage = footerMessage.getLodgingEnrichedMessage()) == null) ? null : lodgingEnrichedMessage.getValue();
                String analyticsPayload = cancellationPolicyInfoFragment.getAnalyticsPayload();
                String str2 = analyticsPayload == null ? str : analyticsPayload;
                C18452r.m46347a(C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "propertyContentSectionGroupDivider"), interfaceC3048aMo12172C, 0);
                m164176t(null, text, lodgingDetailedTimeline.m221735b(), str2, value, interfaceC3048aMo12172C, 0, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: mf2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164130D(cancellationPolicyInfoFragment, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m164128B(InterfaceC53426d3 interfaceC53426d3, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164182z(interfaceC53426d3, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m164129C(CancellationPolicyInfoFragment cancellationPolicyInfoFragment, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164127A(cancellationPolicyInfoFragment, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m164130D(CancellationPolicyInfoFragment cancellationPolicyInfoFragment, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164127A(cancellationPolicyInfoFragment, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m164131E(final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1403752431);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                str = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1403752431, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.Heading (CancellationPolicyTimeline.kt:268)");
            }
            um0 um0Var = C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())) ? um0.f202304k : um0.f202303j;
            if (str != null) {
                EgdsHeading egdsHeading = new EgdsHeading(str, um0Var);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Cancellation Policy Timeline Header");
                interfaceC3048aMo12172C.mo12271u(2075234530);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: mf2.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C52184u.m164132F((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164133G(str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m164132F(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 0.0f);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m164133G(String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164131E(str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m164134H(final boolean z14, final boolean z15, final MessageSections.MessageSection messageSection, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48128C5;
        float fM48128C52;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1823077384);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(messageSection) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1823077384, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.MessageSectionCardContent (CancellationPolicyTimeline.kt:463)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1077840590);
                fM48128C5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1077841422);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(1077843630);
                fM48128C52 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1077844462);
                fM48128C52 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(1639364102, true, new b(fM48128C5, fM48128C52, str, messageSection), interfaceC3048aMo12172C, 54), 2, null), null, interfaceC3048aMo12172C, EGDSCardContent.f272734d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164135I(z14, z15, messageSection, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m164135I(boolean z14, boolean z15, MessageSections.MessageSection messageSection, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164134H(z14, z15, messageSection, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m164136J(final InterfaceC53449i1<LodgingPolicy> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1313746616);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1313746616, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.MessageSections (CancellationPolicyTimeline.kt:425)");
            }
            List<MessageSections.MessageSection> listM221587a = interfaceC53449i1.getValue().getMessageSections().m221587a();
            int i16 = 0;
            for (Object obj : listM221587a) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                MessageSections.MessageSection messageSection = (MessageSections.MessageSection) obj;
                String str = messageSection.getPrimaryInfo().getPrimaryInfo().getHeading().getText() + " " + messageSection.getPrimaryInfo().getPrimaryInfo().getSubheading().getText();
                SecondaryInfo.Title title = messageSection.getSecondaryInfo().getSecondaryInfo().getTitle();
                List listM123532s = C41063f.m123532s(str, title != null ? title.getText() : null, messageSection.getSecondaryInfo().getSecondaryInfo().m221703a());
                EnumC68178c enumC68178c = EnumC68178c.f272727d;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, i16 == 0 ? "Cancellation Policy Timeline Messages" : "");
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1108138563, true, new c(i16, listM221587a, messageSection, listM123532s), interfaceC3048aMo12172C, 54);
                int i18 = i16;
                List<MessageSections.MessageSection> list = listM221587a;
                C18436j.m46020j(false, modifierM15206a, null, null, enumC68178c, false, false, false, null, null, interfaceC76973aM241308e, interfaceC3048aMo12172C, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
                interfaceC3048aMo12172C.mo12271u(1166310959);
                if (i18 != C41063f.m123529p(list)) {
                    C18452r.m46347a(companion, interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
                listM221587a = list;
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C52184u.m164137K(interfaceC53449i1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m164137K(InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164136J(interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m164138L(final Modifier modifier, final LodgingStepIndicator.Stepper stepper, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1937759023);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(stepper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1937759023, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.NodeText (CancellationPolicyTimeline.kt:395)");
            }
            EnumC52075c enumC52075c = stepper.getState() == m32.f195479i ? EnumC52075c.f208143n : EnumC52075c.f208134e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            String text = stepper.getText().getText();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, enumC52075c, 0, null, 13, null);
            int i16 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(text, cVar, companion2, 0, 0, null, interfaceC3048aMo12172C, (i16 << 3) | 384, 56);
            LodgingStepIndicator.Track track = stepper.getTrack();
            LodgingStepIndicator.Text1 text2 = track != null ? track.getText() : null;
            interfaceC3048aMo12172C.mo12271u(-296785816);
            if (text2 != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C18465v0.m46468a(text2.getText(), new AbstractC52073a.c(null, EnumC52075c.f208143n, 0, null, 13, null), companion2, 0, 0, null, interfaceC3048aMo12172C, (i16 << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-296776875);
            if (!z14) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164139M(modifier, stepper, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m164139M(Modifier modifier, LodgingStepIndicator.Stepper stepper, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164138L(modifier, stepper, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m164140N(final List<LodgingDetailedTimeline.Policy> list, final InterfaceC53449i1<LodgingPolicy> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(477748951);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(477748951, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.Tabs (CancellationPolicyTimeline.kt:296)");
            }
            int i16 = i15;
            AbstractC40124b.f fVar = AbstractC40124b.f.f156122f;
            List<LodgingDetailedTimeline.Policy> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LodgingPolicy.Title title = ((LodgingDetailedTimeline.Policy) it.next()).getLodgingPolicy().getTitle();
                String text = title != null ? title.getText() : null;
                if (text == null) {
                    text = "";
                }
                arrayList.add(new EGDSTab(text, true));
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(482591007);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: mf2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52184u.m164141O((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), "Cancellation Policy Timeline Tabs");
            interfaceC3048aMo12172C.mo12271u(482584211);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list) | ((i16 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: mf2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52184u.m164142P(interfaceC53449i1, list, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C6305f.m27638b(fVar, arrayList, modifierM15206a, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, AbstractC40124b.f.f156124h, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164143Q(list, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m164141O(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m164142P(InterfaceC53449i1 interfaceC53449i1, List list, int i14) {
        interfaceC53449i1.setValue(((LodgingDetailedTimeline.Policy) list.get(i14)).getLodgingPolicy());
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m164143Q(List list, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164140N(list, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m164144R(final InterfaceC53449i1<LodgingPolicy> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        LodgingStepIndicator.Text1 text;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-319886000);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-319886000, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.Timeline (CancellationPolicyTimeline.kt:335)");
            }
            LodgingPolicy.StepIndicator stepIndicator = interfaceC53449i1.getValue().getStepIndicator();
            String accessibilityLabel = stepIndicator.getLodgingStepIndicator().getAccessibilityLabel();
            List<LodgingStepIndicator.Stepper> listM219306b = stepIndicator.getLodgingStepIndicator().m219306b();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM219306b.iterator();
            while (true) {
                String accessibility = null;
                if (!it.hasNext()) {
                    break;
                }
                LodgingStepIndicator.Track track = ((LodgingStepIndicator.Stepper) it.next()).getTrack();
                if (track != null && (text = track.getText()) != null) {
                    accessibility = text.getAccessibility();
                }
                if (accessibility != null) {
                    arrayList.add(accessibility);
                }
            }
            final List listM123532s = C41063f.m123532s(accessibilityLabel, arrayList);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C2008g.e eVarM7435p = c2008g.m7435p(fM48461s5, companion.m12804g());
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6777c(C2043r1.m7573h(companion2, 0.0f, 1, null), C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(c18518c.m48143E4(interfaceC3048aMo12172C, i16))), "Cancellation Policy Timeline Visual");
            interfaceC3048aMo12172C.mo12271u(1446238538);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM123532s);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: mf2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52184u.m164145S(listM123532s, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7563G = C2043r1.m7563G(C1998d1.m7348k(C2043r1.m7573h(companion2, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i16)), null, true, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7563G);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-404543937);
            int i17 = 0;
            for (Object obj : stepIndicator.getLodgingStepIndicator().m219306b()) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C41063f.m123537x();
                }
                m164149W((LodgingStepIndicator.Stepper) obj, i17 == C41063f.m123529p(stepIndicator.getLodgingStepIndicator().m219306b()), interfaceC3048aMo12172C, 0);
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C52184u.m164146T(interfaceC53449i1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m164145S(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, CollectionsKt.m123302E0(list, null, null, null, 0, null, null, 63, null));
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m164146T(InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164144R(interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m164147U(final InterfaceC53449i1<LodgingPolicy> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2086748245);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2086748245, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.TimelineContent (CancellationPolicyTimeline.kt:320)");
            }
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(1147074157, true, new d(interfaceC53449i1), interfaceC3048aMo12172C, 54), 2, null), null, interfaceC3048aMo12172C, EGDSCardContent.f272734d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164148V(interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m164148V(InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164147U(interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m164149W(final LodgingStepIndicator.Stepper stepper, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2075767842);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(stepper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2075767842, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.TimelineNode (CancellationPolicyTimeline.kt:380)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            CircleParameters circleParametersM164158c0 = m164158c0(stepper.getState(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-572075406);
            LineParameters lineParametersM164160d0 = !z14 ? m164160d0(stepper.getState(), interfaceC3048aMo12172C, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            C68659e.m214638c(companion, 0.0f, circleParametersM164158c0, lineParametersM164160d0, C76975c.m241308e(-932089472, true, new e(stepper, z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (CircleParameters.f275108d << 6) | 24582 | (LineParameters.f275123c << 9), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164150X(stepper, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m164150X(LodgingStepIndicator.Stepper stepper, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164149W(stepper, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final CircleParameters m164158c0(m32 m32Var, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        CircleParameters circleParametersM214635a;
        interfaceC3048a.mo12271u(27382310);
        if (C3049b.m12463J()) {
            C3049b.m12472S(27382310, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.circleParametersForState (CancellationPolicyTimeline.kt:539)");
        }
        int i15 = f.f208874a[m32Var.ordinal()];
        if (i15 == 1) {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(265802230);
            circleParametersM214635a = C68656b.f275112a.m214635a(0.0f, C18516a.f60310a.m47489co(interfaceC3048a2, C18516a.f60311b), null, interfaceC3048a2, C68656b.f275113b << 9, 5);
            interfaceC3048a2.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(265807999);
            circleParametersM214635a = C68656b.f275112a.m214635a(0.0f, Color.INSTANCE.m13137g(), new StrokeParameters(C18516a.f60310a.m47489co(interfaceC3048a2, C18516a.f60311b), C18518c.f60317a.m48388j4(interfaceC3048a2, C18518c.f60318b), null), interfaceC3048a2, (StrokeParameters.f275128c << 6) | 48 | (C68656b.f275113b << 9), 1);
            interfaceC3048a2.mo12262r();
        } else {
            if (i15 != 3 && i15 != 4) {
                interfaceC3048a.mo12271u(265800463);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(265819522);
            circleParametersM214635a = C68656b.f275112a.m214635a(0.0f, Color.INSTANCE.m13137g(), new StrokeParameters(C18516a.f60310a.m47462bo(interfaceC3048a, C18516a.f60311b), C18518c.f60317a.m48326b6(interfaceC3048a, C18518c.f60318b), null), interfaceC3048a, (StrokeParameters.f275128c << 6) | 48 | (C68656b.f275113b << 9), 1);
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return circleParametersM214635a;
    }

    /* renamed from: d0 */
    public static final LineParameters m164160d0(m32 m32Var, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        LineParameters lineParametersM214645a;
        interfaceC3048a.mo12271u(1826112870);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1826112870, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.lineParametersForState (CancellationPolicyTimeline.kt:522)");
        }
        int i15 = f.f208874a[m32Var.ordinal()];
        if (i15 == 1) {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(323868032);
            C68661g c68661g = C68661g.f275126a;
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            lineParametersM214645a = c68661g.m214645a(0.0f, c18516a.m47489co(interfaceC3048a2, i16), Color.m13116j(c18516a.m47489co(interfaceC3048a2, i16)), 0.0f, 0.0f, interfaceC3048a2, C68661g.f275127b << 15, 25);
            interfaceC3048a2.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(323875838);
            C68661g c68661g2 = C68661g.f275126a;
            C18516a c18516a2 = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            interfaceC3048a2 = interfaceC3048a;
            lineParametersM214645a = c68661g2.m214645a(0.0f, c18516a2.m47462bo(interfaceC3048a, i17), Color.m13116j(c18516a2.m47462bo(interfaceC3048a, i17)), 0.0f, 0.0f, interfaceC3048a2, C68661g.f275127b << 15, 25);
            interfaceC3048a2.mo12262r();
        } else {
            if (i15 != 3 && i15 != 4) {
                interfaceC3048a.mo12271u(323865941);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1450461969);
            interfaceC3048a.mo12262r();
            lineParametersM214645a = null;
            interfaceC3048a2 = interfaceC3048a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return lineParametersM214645a;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164176t(androidx.compose.p019ui.Modifier r30, final java.lang.String r31, @org.jetbrains.annotations.NotNull final java.util.List<sy.LodgingDetailedTimeline.Policy> r32, java.lang.String r33, java.lang.String r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mf2.C52184u.m164176t(androidx.compose.ui.Modifier, java.lang.String, java.util.List, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m164177u(InterfaceC74590v interfaceC74590v, String str) {
        C55047a.m171263c(interfaceC74590v, str, null, 2, null);
        C55047a.m171261a(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m164178v(Modifier modifier, String str, List list, String str2, String str3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164176t(modifier, str, list, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m164179w(Modifier modifier, String str, List list, String str2, String str3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164176t(modifier, str, list, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164180x(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final sy.LodgingDetailedTimeline r19, java.lang.String r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mf2.C52184u.m164180x(androidx.compose.ui.Modifier, sy.r5, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m164181y(Modifier modifier, LodgingDetailedTimeline lodgingDetailedTimeline, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164180x(modifier, lodgingDetailedTimeline, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m164182z(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<CancellationPolicyInfoQuery.Data>> state, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-273025521);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                str = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-273025521, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.cancellationpolicy.CancellationPolicyTimelineWithDivider (CancellationPolicyTimeline.kt:117)");
            }
            AbstractC76863d<CancellationPolicyInfoQuery.Data> value = state.getValue();
            if (!(value instanceof AbstractC76863d.Loading)) {
                if (value instanceof AbstractC76863d.Success) {
                    CancellationPolicyInfoQuery.Data dataMo240752a = state.getValue().mo240752a();
                    CancellationPolicyInfoQuery.CancellationPolicyInfo cancellationPolicyInfo = dataMo240752a != null ? dataMo240752a.getCancellationPolicyInfo() : null;
                    m164127A(cancellationPolicyInfo != null ? cancellationPolicyInfo.getCancellationPolicyInfoFragment() : null, str, interfaceC3048aMo12172C, i16 & 112, 0);
                } else if (!(value instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mf2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52184u.m164128B(state, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
