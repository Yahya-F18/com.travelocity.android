package ee2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ee2.C24650g0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p658v0.C76975c;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qc3.AbstractC62206h;
import qc3.EGDSImageAttributes;
import qc3.EnumC62199a;

/* compiled from: PBPackageSearchOldEntryCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aF\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0017\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lee2/f;", "pbBundledEntryCardVO", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lee2/b;", "Lkotlin/ParameterName;", "name", "actionData", "", "onPackageSearchExploreCLick", "g", "(Lee2/f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "imageUrl", "imageDescription", "o", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "m", "(Lee2/f;Landroidx/compose/runtime/a;I)V", "Lee2/d;", "action", "Lkotlin/Function0;", "j", "(Lee2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ee2.g0 */
/* loaded from: classes19.dex */
public final class C24650g0 {

    /* compiled from: PBPackageSearchOldEntryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ee2.g0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PBBundledEntryCardVO f88003d;

        /* renamed from: e */
        public final /* synthetic */ Function1<PBBundledEntryCardAction, Unit> f88004e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PBBundledEntryCardVO pBBundledEntryCardVO, Function1<? super PBBundledEntryCardAction, Unit> function1) {
            this.f88003d = pBBundledEntryCardVO;
            this.f88004e = function1;
        }

        /* renamed from: h */
        public static final Unit m72903h(PBBundledEntryCardVO pBBundledEntryCardVO, Function1 function1) {
            PBBundledEntryCardAction action = pBBundledEntryCardVO.getAction();
            if (action != null) {
                function1.invoke(action);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m72904g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1895895051, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.prebundle.PBPackageSearchOldEntryCard.<anonymous> (PBPackageSearchOldEntryCard.kt:45)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7555a = C2042r0.m7555a(companion, EnumC2048t0.Min);
            final PBBundledEntryCardVO pBBundledEntryCardVO = this.f88003d;
            final Function1<PBBundledEntryCardAction, Unit> function1 = this.f88004e;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7555a);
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
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7569d = C2043r1.m7569d(C2043r1.m7557A(companion, c18518c.m48151F4(interfaceC3048a, i15)), 0.0f, 1, null);
            PBBundledEntryCardImages pBBundledEntryCardImages = (PBBundledEntryCardImages) CollectionsKt.m123361v0(pBBundledEntryCardVO.m72871d());
            String strValueOf = String.valueOf(pBBundledEntryCardImages != null ? pBBundledEntryCardImages.getUrl() : null);
            PBBundledEntryCardImages pBBundledEntryCardImages2 = (PBBundledEntryCardImages) CollectionsKt.m123361v0(pBBundledEntryCardVO.m72871d());
            C24650g0.m72898o(modifierM7569d, strValueOf, String.valueOf(pBBundledEntryCardImages2 != null ? pBBundledEntryCardImages2.getDescription() : null), interfaceC3048a, 0);
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            C24650g0.m72896m(pBBundledEntryCardVO, interfaceC3048a, 0);
            PBBundledEntryCardButton button = pBBundledEntryCardVO.getButton();
            interfaceC3048a.mo12271u(-269313998);
            boolean zMo12268t = interfaceC3048a.mo12268t(pBBundledEntryCardVO) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ee2.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C24650g0.a.m72903h(pBBundledEntryCardVO, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C24650g0.m72893j(button, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48152F5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m72904g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PBPackageSearchOldEntryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ee2.g0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f88005d;

        /* renamed from: e */
        public final /* synthetic */ String f88006e;

        public b(String str, String str2) {
            this.f88005d = str;
            this.f88006e = str2;
        }

        /* renamed from: a */
        public final void m72905a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1511801099, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.prebundle.Thumbnail.<anonymous>.<anonymous> (PBPackageSearchOldEntryCard.kt:81)");
            }
            Modifier modifierM7576k = C2043r1.m7576k(Modifier.INSTANCE, C18518c.f60317a.m48175I4(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            C18399a0.m45665a(this.f88006e, new EGDSImageAttributes(new AbstractC62206h.Remote(this.f88005d, false, null, false, 14, null), null, EnumC62199a.f247576m, null, null, 0, 58, null), modifierM7576k, false, null, null, null, null, interfaceC3048a, 0, 248);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m72905a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m72890g(@org.jetbrains.annotations.NotNull final ee2.PBBundledEntryCardVO r20, androidx.compose.p019ui.Modifier r21, kotlin.jvm.functions.Function1<? super ee2.PBBundledEntryCardAction, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ee2.C24650g0.m72890g(ee2.f, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m72891h(PBBundledEntryCardAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m72892i(PBBundledEntryCardVO pBBundledEntryCardVO, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m72890g(pBBundledEntryCardVO, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m72893j(final ee2.PBBundledEntryCardButton r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            r0 = r19
            r1 = r22
            r2 = r23
            r3 = -1968479223(0xffffffff8aab6409, float:-1.650433E-32)
            r4 = r21
            androidx.compose.runtime.a r8 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r8.mo12268t(r0)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2f
            r4 = r4 | 48
        L2c:
            r6 = r20
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r20
            boolean r7 = r8.mo12203Q(r6)
            if (r7 == 0) goto L3e
            r7 = 32
            goto L40
        L3e:
            r7 = 16
        L40:
            r4 = r4 | r7
        L41:
            r7 = r4 & 19
            r9 = 18
            if (r7 != r9) goto L53
            boolean r7 = r8.mo12229d()
            if (r7 != 0) goto L4e
            goto L53
        L4e:
            r8.mo12256p()
            r5 = r6
            goto Lb6
        L53:
            if (r5 == 0) goto L75
            r5 = -282066556(0xffffffffef300184, float:-5.4471194E28)
            r8.mo12271u(r5)
            java.lang.Object r5 = r8.mo12199O()
            androidx.compose.runtime.a$a r6 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r6 = r6.m12453a()
            if (r5 != r6) goto L6f
            ee2.d0 r5 = new ee2.d0
            r5.<init>()
            r8.mo12187I(r5)
        L6f:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r8.mo12262r()
            goto L76
        L75:
            r5 = r6
        L76:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L82
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.lodging.propertyListing.prebundle.PBPackageSearchOldEntryCardExplorePackageButton (PBPackageSearchOldEntryCard.kt:136)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r6, r7)
        L82:
            xb3.a r9 = new xb3.a
            xb3.k$h r10 = new xb3.k$h
            xb3.h r3 = xb3.EnumC82438h.f340252f
            r10.<init>(r3)
            if (r0 == 0) goto L93
            java.lang.String r3 = r0.getPrimary()
        L91:
            r12 = r3
            goto L95
        L93:
            r3 = 0
            goto L91
        L95:
            r17 = 122(0x7a, float:1.71E-43)
            r18 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r3 = r4 & 112(0x70, float:1.57E-43)
            r10 = 12
            r6 = 0
            r7 = 0
            r4 = r9
            r9 = r3
            com.expediagroup.egds.components.core.composables.EGDSButtonKt.m45617f(r4, r5, r6, r7, r8, r9, r10)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lb6
            androidx.compose.runtime.C3049b.m12471R()
        Lb6:
            n0.i2 r3 = r8.mo12181F()
            if (r3 == 0) goto Lc4
            ee2.e0 r4 = new ee2.e0
            r4.<init>()
            r3.mo12535a(r4)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ee2.C24650g0.m72893j(ee2.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m72894k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m72895l(PBBundledEntryCardButton pBBundledEntryCardButton, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m72893j(pBBundledEntryCardButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m72896m(final PBBundledEntryCardVO pBBundledEntryCardVO, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1109392029);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(pBBundledEntryCardVO) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1109392029, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.prebundle.PBPackageSearchOldEntryCardHeaders (PBPackageSearchOldEntryCard.kt:95)");
            }
            C81400d.a aVar = new C81400d.a(0, 1, null);
            int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, EnumC52076d.f208149f.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
            try {
                aVar.m257448g(pBBundledEntryCardVO.getHeading());
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257456o);
                C81400d c81400dM257458q = aVar.m257458q();
                AbstractC52073a.d dVar = new AbstractC52073a.d(null, null, 0, null, 15, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18465v0.m46469b(c81400dM257458q, dVar, C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 5, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
                aVar = new C81400d.a(0, 1, null);
                iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, EnumC52076d.f208148e.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    aVar.m257448g(CollectionsKt.m123302E0(pBBundledEntryCardVO.m72873f(), "\n", null, null, 0, null, null, 62, null));
                    aVar.m257453l(iM257456o);
                    C18465v0.m46469b(aVar.m257458q(), new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 5, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                } finally {
                }
            } finally {
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ee2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24650g0.m72897n(pBBundledEntryCardVO, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m72897n(PBBundledEntryCardVO pBBundledEntryCardVO, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m72896m(pBBundledEntryCardVO, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m72898o(final Modifier modifier, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2009197006);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2009197006, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.prebundle.Thumbnail (PBPackageSearchOldEntryCard.kt:73)");
            }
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
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2813t.m11183a(null, C2329e.m8722f(c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 6, null), 0L, 0L, null, 0.0f, C76975c.m241308e(1511801099, true, new b(str, str2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 61);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ee2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24650g0.m72899p(modifier, str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m72899p(Modifier modifier, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m72898o(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
