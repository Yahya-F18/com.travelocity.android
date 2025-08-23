package ba2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBasicSectionHeading;
import ge.EgdsHeading;
import java.util.List;
import kb3.EnumC39133a;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import md0.um0;
import md3.AbstractC52077e;
import nc3.EGDSExpandoListItem;
import p307i2.C33519j;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p716wu.EgdsInsurtechExpandoCard;
import p716wu.EgdsInsurtechImageCard;
import p716wu.InsurtechBreakupSectionFragment;
import p716wu.InsurtechPrimaryProductDetails;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import s72.C68032h;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: InsurtechPrimaryProductDetails.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0015\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a1\u0010 \u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b \u0010!¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwu/t;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", PhoneLaunchActivity.TAG, "(Lwu/t;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lnc3/a;", "o", "(Lwu/t;Landroidx/compose/runtime/a;I)Ljava/util/List;", "", "isExpand", "Ltz2/v;", "tracking", "s", "(ZLwu/t;Ltz2/v;)V", "Lwu/t$d;", "productSummary", "Lwu/t$c;", "productSection", "l", "(Lwu/t$d;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lwu/e;", "productSummaryData", "j", "(Lwu/e;Landroidx/compose/runtime/a;I)V", "", "breakupSectionTitle", "Lwu/k$a;", "breakupSectionContent", "isLast", "h", "(Ljava/lang/String;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "isExpanded", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ba2.f */
/* loaded from: classes19.dex */
public final class C6278f {

    /* compiled from: InsurtechPrimaryProductDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ba2.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechPrimaryProductDetails f32618d;

        public a(InsurtechPrimaryProductDetails insurtechPrimaryProductDetails) {
            this.f32618d = insurtechPrimaryProductDetails;
        }

        /* renamed from: a */
        public final void m27571a(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            UIGraphicFragment uIGraphicFragment;
            UIGraphicFragment.OnIcon onIcon;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-74019696, i14, -1, "com.eg.shareduicomponents.insurtech.internal.primaryProductDetails.egdsExpandoListAttributesList.<anonymous> (InsurtechPrimaryProductDetails.kt:108)");
            }
            InsurtechPrimaryProductDetails.Header header = this.f32618d.getHeader();
            Icon icon = null;
            EgdsBasicSectionHeading egdsBasicSectionHeading = header != null ? header.getEgdsBasicSectionHeading() : null;
            if (egdsBasicSectionHeading != null) {
                C2008g c2008g = C2008g.f10113a;
                C2008g.e eVarM7426g = c2008g.m7426g();
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12809l = companion.m12809l();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "Playback Component header");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12809l, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                EgdsBasicSectionHeading.Graphic graphic = egdsBasicSectionHeading.getGraphic();
                if (graphic != null && (uIGraphicFragment = graphic.getUIGraphicFragment()) != null && (onIcon = uIGraphicFragment.getOnIcon()) != null) {
                    icon = onIcon.getIcon();
                }
                interfaceC3048a.mo12271u(546622657);
                if (icon == null) {
                    i15 = 0;
                } else {
                    Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048a, 48, 0);
                    interfaceC3048a.mo12271u(546624708);
                    if (numM195972m == null) {
                        i15 = 0;
                    } else {
                        i15 = 0;
                        C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048a, 0), C68031g.m213507b(icon.getSize()), C1998d1.m7352o(companion2, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), null, C68032h.m213511b(icon.getTheme()), interfaceC3048a, 0, 8);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, i15);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, i15);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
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
                C62931l.m195906b(null, new EgdsHeading(egdsBasicSectionHeading.getHeading().getEgdsHeading().getText(), um0.f202306m), EnumC39133a.f151749g, null, 0, interfaceC3048a, 384, 25);
                String subheading = egdsBasicSectionHeading.getSubheading();
                interfaceC3048a.mo12271u(-982672077);
                if (subheading != null) {
                    C18400a1.m45685a(C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), new EGDSTypographyAttributes(subheading, null, true, null, null, C33519j.INSTANCE.m99530f(), 26, null), AbstractC52077e.u.f208350b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.u.f208359k << 6), 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m27571a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechPrimaryProductDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ba2.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechPrimaryProductDetails f32619d;

        public b(InsurtechPrimaryProductDetails insurtechPrimaryProductDetails) {
            this.f32619d = insurtechPrimaryProductDetails;
        }

        /* renamed from: a */
        public final void m27572a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2138396241, i14, -1, "com.eg.shareduicomponents.insurtech.internal.primaryProductDetails.egdsExpandoListAttributesList.<anonymous> (InsurtechPrimaryProductDetails.kt:148)");
            }
            C6278f.m27563l(this.f32619d.getProductSummary(), this.f32619d.m256028c(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m27572a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m27557f(@org.jetbrains.annotations.NotNull final p716wu.InsurtechPrimaryProductDetails r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r0 = r20
            r1 = r23
            r2 = r24
            java.lang.String r3 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r3 = -1077106044(0xffffffffbfccaa84, float:-1.5989537)
            r4 = r22
            androidx.compose.runtime.a r9 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L1b
            r4 = r1 | 6
            goto L2b
        L1b:
            r4 = r1 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r9.mo12203Q(r0)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r1
            goto L2b
        L2a:
            r4 = r1
        L2b:
            r5 = r2 & 2
            if (r5 == 0) goto L34
            r4 = r4 | 48
        L31:
            r6 = r21
            goto L46
        L34:
            r6 = r1 & 48
            if (r6 != 0) goto L31
            r6 = r21
            boolean r7 = r9.mo12268t(r6)
            if (r7 == 0) goto L43
            r7 = 32
            goto L45
        L43:
            r7 = 16
        L45:
            r4 = r4 | r7
        L46:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L58
            boolean r7 = r9.mo12229d()
            if (r7 != 0) goto L53
            goto L58
        L53:
            r9.mo12256p()
            r12 = r6
            goto Lbe
        L58:
            if (r5 == 0) goto L5e
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            r12 = r5
            goto L5f
        L5e:
            r12 = r6
        L5f:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L6b
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.insurtech.internal.primaryProductDetails.InsurtechPrimaryProductDetails (InsurtechPrimaryProductDetails.kt:75)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L6b:
            r3 = r4 & 14
            java.util.List r4 = m27566o(r0, r9, r3)
            java.lang.String r3 = "Playback Component"
            androidx.compose.ui.Modifier r3 = androidx.compose.p019ui.platform.C3519q2.m15206a(r12, r3)
            com.expediagroup.egds.tokens.c r5 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r6 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r7 = r5.m48107A0(r9, r6)
            int r8 = com.expediagroup.egds.tokens.C18515R.color.neutral__1__200
            r10 = 0
            long r10 = p607t1.C71323b.m223039a(r8, r9, r10)
            androidx.compose.foundation.j r7 = androidx.compose.foundation.C1962k.m7183a(r7, r10)
            float r8 = r5.m48361g1(r9, r6)
            androidx.compose.foundation.shape.d r8 = androidx.compose.foundation.shape.C2329e.m8720d(r8)
            androidx.compose.ui.Modifier r13 = androidx.compose.foundation.BorderKt.m6643e(r3, r7, r8)
            float r17 = r5.m48120B5(r9, r6)
            float r14 = r5.m48120B5(r9, r6)
            float r16 = r5.m48120B5(r9, r6)
            r18 = 2
            r19 = 0
            r15 = 0
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.C1998d1.m7352o(r13, r14, r15, r16, r17, r18, r19)
            r10 = 3456(0xd80, float:4.843E-42)
            r11 = 16
            r6 = 0
            r7 = 0
            r8 = 0
            com.expediagroup.egds.components.core.composables.C18460t.m46397a(r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lbe
            androidx.compose.runtime.C3049b.m12471R()
        Lbe:
            n0.i2 r3 = r9.mo12181F()
            if (r3 == 0) goto Lcc
            ba2.a r4 = new ba2.a
            r4.<init>()
            r3.mo12535a(r4)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.C6278f.m27557f(wu.t, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m27558g(InsurtechPrimaryProductDetails insurtechPrimaryProductDetails, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m27557f(insurtechPrimaryProductDetails, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0149  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m27559h(final java.lang.String r24, final java.util.List<p716wu.InsurtechBreakupSectionFragment.Content> r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 1121
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.C6278f.m27559h(java.lang.String, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m27560i(String str, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m27559h(str, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m27561j(final EgdsInsurtechImageCard egdsInsurtechImageCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-41175212);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsInsurtechImageCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-41175212, i15, -1, "com.eg.shareduicomponents.insurtech.internal.primaryProductDetails.InsurtechProductSummary (InsurtechPrimaryProductDetails.kt:197)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 5, null), "product summary");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, companion2, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            String title = egdsInsurtechImageCard.getTitle();
            interfaceC3048aMo12172C.mo12271u(1281239871);
            if (title != null) {
                C18400a1.m45685a(null, new EGDSTypographyAttributes(title, null, true, null, null, C33519j.INSTANCE.m99530f(), 26, null), AbstractC52077e.u.f208350b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.u.f208359k << 6), 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            EgdsInsurtechImageCard.Image image = egdsInsurtechImageCard.getImage();
            Image image2 = image != null ? image.getImage() : null;
            interfaceC3048aMo12172C.mo12271u(135101356);
            if (image2 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(image2.m120543g(), false, null, false, 14, null), null, null, new AbstractC62205g.SizeValue(c18518c.m48460s4(interfaceC3048aMo12172C, i16), c18518c.m48135D4(interfaceC3048aMo12172C, i16), null), EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8102);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ba2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6278f.m27562k(egdsInsurtechImageCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m27562k(EgdsInsurtechImageCard egdsInsurtechImageCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m27561j(egdsInsurtechImageCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m27563l(final InsurtechPrimaryProductDetails.ProductSummary productSummary, final List<InsurtechPrimaryProductDetails.ProductSection> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-406020246);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(productSummary) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-406020246, i15, -1, "com.eg.shareduicomponents.insurtech.internal.primaryProductDetails.PlaybackComponentExpandedSection (InsurtechPrimaryProductDetails.kt:176)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Playback Component expanded section");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            EgdsInsurtechImageCard egdsInsurtechImageCard = productSummary != null ? productSummary.getEgdsInsurtechImageCard() : null;
            interfaceC3048aMo12172C.mo12271u(894536238);
            if (egdsInsurtechImageCard != null) {
                m27561j(egdsInsurtechImageCard, interfaceC3048aMo12172C, 0);
                C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(894541606);
            if (list != null) {
                int i16 = 0;
                for (Object obj : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    interfaceC3048aMo12172C.mo12271u(894543983);
                    InsurtechBreakupSectionFragment insurtechBreakupSectionFragment = ((InsurtechPrimaryProductDetails.ProductSection) obj).getInsurtechBreakupSectionFragment();
                    m27559h(insurtechBreakupSectionFragment.getTitle(), insurtechBreakupSectionFragment.m255961a(), i16 == list.size() - 1, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i17;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ba2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C6278f.m27564m(productSummary, list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m27564m(InsurtechPrimaryProductDetails.ProductSummary productSummary, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m27563l(productSummary, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final List<EGDSExpandoListItem> m27566o(final InsurtechPrimaryProductDetails insurtechPrimaryProductDetails, InterfaceC3048a interfaceC3048a, int i14) {
        EgdsInsurtechExpandoCard egdsInsurtechExpandoCard;
        interfaceC3048a.mo12271u(-903691980);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-903691980, i14, -1, "com.eg.shareduicomponents.insurtech.internal.primaryProductDetails.egdsExpandoListAttributesList (InsurtechPrimaryProductDetails.kt:100)");
        }
        InsurtechPrimaryProductDetails.Expando expando = insurtechPrimaryProductDetails.getExpando();
        boolean expanded = (expando == null || (egdsInsurtechExpandoCard = expando.getEgdsInsurtechExpandoCard()) == null) ? false : egdsInsurtechExpandoCard.getExpanded();
        interfaceC3048a.mo12271u(517231268);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.valueOf(expanded), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        boolean zM27567p = m27567p(interfaceC53449i1);
        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-74019696, true, new a(insurtechPrimaryProductDetails), interfaceC3048a, 54);
        InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(2138396241, true, new b(insurtechPrimaryProductDetails), interfaceC3048a, 54);
        interfaceC3048a.mo12271u(517308471);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(insurtechPrimaryProductDetails) | interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: ba2.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C6278f.m27569r(insurtechPrimaryProductDetails, tracking, interfaceC53449i1, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        List<EGDSExpandoListItem> listM123518e = C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM27567p, (Function1) objMo12199O2));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123518e;
    }

    /* renamed from: p */
    public static final boolean m27567p(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: q */
    public static final void m27568q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public static final Unit m27569r(InsurtechPrimaryProductDetails insurtechPrimaryProductDetails, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m27570s(z14, insurtechPrimaryProductDetails, interfaceC74590v);
        m27568q(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m27570s(boolean z14, InsurtechPrimaryProductDetails insurtechPrimaryProductDetails, InterfaceC74590v interfaceC74590v) {
        EgdsInsurtechExpandoCard egdsInsurtechExpandoCard;
        EgdsInsurtechExpandoCard.CollapseAnalytics collapseAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        EgdsInsurtechExpandoCard egdsInsurtechExpandoCard2;
        EgdsInsurtechExpandoCard.ExpandAnalytics expandAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        if (z14) {
            InsurtechPrimaryProductDetails.Expando expando = insurtechPrimaryProductDetails.getExpando();
            if (expando == null || (egdsInsurtechExpandoCard2 = expando.getEgdsInsurtechExpandoCard()) == null || (expandAnalytics = egdsInsurtechExpandoCard2.getExpandAnalytics()) == null || (clientSideAnalytics2 = expandAnalytics.getClientSideAnalytics()) == null) {
                return;
            }
            C43319j.m136618b(clientSideAnalytics2, interfaceC74590v, null);
            return;
        }
        InsurtechPrimaryProductDetails.Expando expando2 = insurtechPrimaryProductDetails.getExpando();
        if (expando2 == null || (egdsInsurtechExpandoCard = expando2.getEgdsInsurtechExpandoCard()) == null || (collapseAnalytics = egdsInsurtechExpandoCard.getCollapseAnalytics()) == null || (clientSideAnalytics = collapseAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        C43319j.m136618b(clientSideAnalytics, interfaceC74590v, null);
    }
}
