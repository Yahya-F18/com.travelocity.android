package ks1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import java.util.List;
import kotlin.C35489i1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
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
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ks1.C41652k0;
import md3.AbstractC52073a;
import ns1.C55985e;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import pc3.EnumC59867a;
import ps1.AbstractC60918b;
import qc3.AbstractC62206h;
import sa3.EnumC68130c;
import sb3.AbstractC68185j;
import sb3.EnumC68178c;
import ur1.C76257d;

/* compiled from: AttachmentImageItems.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\n\u001a\u00020\t2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\u000e\u0010\u001f\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010 \u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lps1/b$c;", "imageAttachmentList", "Lns1/e;", "viewModel", "Lur1/d;", "clickProvider", "", "isInverse", "", "r", "(Ljava/util/List;Lns1/e;Lur1/d;ZLandroidx/compose/runtime/a;I)V", "attachmentListItem", "Lkotlin/Function0;", "onClick", "h", "(Lps1/b$c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "isVisible", "Landroidx/compose/foundation/layout/f1;", SpacingElement.JSON_PROPERTY_PADDING, "t", "(ZLandroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", "l", "(ZLandroidx/compose/foundation/layout/f1;Lps1/b$c;Landroidx/compose/runtime/a;I)V", "", "attachmentName", "attachmentUrl", "Lkotlin/Function1;", "onLoadResult", "n", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isSheetVisible", "isSuccessfulLoad", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.k0 */
/* loaded from: classes18.dex */
public final class C41652k0 {

    /* compiled from: AttachmentImageItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.k0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC60918b.c f165563d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f165564e;

        public a(AbstractC60918b.c cVar, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f165563d = cVar;
            this.f165564e = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m131261h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            C41652k0.m131243j(interfaceC53449i1, Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m131262g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(380793817, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageCard.<anonymous> (AttachmentImageItems.kt:84)");
            }
            int i15 = (i14 << 3) & 112;
            C41652k0.m131253t(C41652k0.m131242i(this.f165564e) == null && this.f165563d.getUrl().length() > 0, padding, interfaceC3048a, i15);
            C41652k0.m131245l(Intrinsics.m123810e(C41652k0.m131242i(this.f165564e), Boolean.FALSE), padding, this.f165563d, interfaceC3048a, i15);
            String fileName = this.f165563d.getFileName();
            String url = this.f165563d.getUrl();
            interfaceC3048a.mo12271u(1765449445);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f165564e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ks1.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41652k0.a.m131261h(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C41652k0.m131247n(fileName, url, (Function1) objMo12199O, interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m131262g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachmentImageItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.k0$b */
    public static final class b implements Function3<AbstractC60918b.c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C55985e f165565d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f165566e;

        public b(C55985e c55985e, C76257d c76257d) {
            this.f165565d = c55985e;
            this.f165566e = c76257d;
        }

        /* renamed from: i */
        private static final boolean m131265i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: k */
        private static final void m131266k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final Unit m131267m(InterfaceC53449i1 interfaceC53449i1) {
            m131266k(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m131268n(InterfaceC53449i1 interfaceC53449i1) {
            m131266k(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m131269h(AbstractC60918b.c attachmentListItem, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(attachmentListItem) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1963440639, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageItems.<anonymous> (AttachmentImageItems.kt:44)");
            }
            interfaceC3048a.mo12271u(1751776984);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            boolean zM131265i = m131265i(interfaceC53449i1);
            C55985e c55985e = this.f165565d;
            C76257d c76257d = this.f165566e;
            interfaceC3048a.mo12271u(1751786136);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ks1.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41652k0.b.m131267m(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C41666p.m131327v(zM131265i, attachmentListItem, c55985e, c76257d, (Function0) objMo12199O2, interfaceC3048a, ((i14 << 3) & 112) | 24576);
            interfaceC3048a.mo12271u(1751789743);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ks1.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41652k0.b.m131268n(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C41652k0.m131241h(attachmentListItem, (Function0) objMo12199O3, interfaceC3048a, (i14 & 14) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC60918b.c cVar, InterfaceC3048a interfaceC3048a, Integer num) {
            m131269h(cVar, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m131241h(final AbstractC60918b.c cVar, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(504013398);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(cVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(504013398, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageCard (AttachmentImageItems.kt:66)");
            }
            interfaceC3048aMo12172C.mo12271u(1581506500);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46022l(true, false, C2258n.m8470c(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48127C4(interfaceC3048aMo12172C, C18518c.f60318b)), m131242i(interfaceC53449i1) != null, C71330i.m223057b(C9130R.string.conv_attachment_click_content_description, interfaceC3048aMo12172C, 0), C77024i.m241438h(C77024i.INSTANCE.m241448d()), function0), m131242i(interfaceC53449i1) != null ? function0 : null, null, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(380793817, true, new a(cVar, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048a2, 196662, 48, 2000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41652k0.m131244k(cVar, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Boolean m131242i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: j */
    public static final void m131243j(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
        interfaceC53449i1.setValue(bool);
    }

    /* renamed from: k */
    public static final Unit m131244k(AbstractC60918b.c cVar, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131241h(cVar, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m131245l(final boolean z14, final InterfaceC2006f1 interfaceC2006f1, final AbstractC60918b.c cVar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(840405457);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(cVar) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(840405457, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageError (AttachmentImageItems.kt:119)");
            }
            if (z14 || StringsKt.m130339n0(cVar.getUrl())) {
                Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, interfaceC2006f1);
                C2008g c2008g = C2008g.f10113a;
                float fM48304Z = C18518c.f60317a.m48304Z(interfaceC3048aMo12172C, C18518c.f60318b);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7436q(fM48304Z, companion.m12806i()), companion.m12804g(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7347j);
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
                interfaceC3048aMo12172C.mo12271u(713461094);
                AbstractC31158c abstractC31158cM190293d = cVar.m190293d(interfaceC3048aMo12172C, 0);
                EnumC59867a enumC59867a = EnumC59867a.f237977h;
                String fileName = cVar.getFileName();
                Long fileSize = cVar.getFileSize();
                String mimeType = cVar.getMimeType();
                InterfaceC3070c.b bVarM12804g = companion.m12804g();
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                AbstractC52073a.b bVar2 = new AbstractC52073a.b(null, null, 0, null, 15, null);
                int i16 = AbstractC52073a.b.f208126f;
                C35489i1.m105971g(abstractC31158cM190293d, enumC59867a, fileName, fileSize, mimeType, bVarM12804g, bVar, bVar2, interfaceC3048aMo12172C, (i16 << 18) | 196656 | (i16 << 21), 0);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41652k0.m131246m(z14, interfaceC2006f1, cVar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m131246m(boolean z14, InterfaceC2006f1 interfaceC2006f1, AbstractC60918b.c cVar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131245l(z14, interfaceC2006f1, cVar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m131247n(final String str, String str2, final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1949126549);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1949126549, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageItem (AttachmentImageItems.kt:149)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str2, false, null, false, 4, null);
            str3 = str2;
            String strM130407J = C41405k.m130407J(str, "_", " ", false, 4, null);
            interfaceC3048aMo12172C.mo12271u(1770542074);
            int i17 = i16 & 896;
            boolean z14 = i17 == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ks1.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41652k0.m131248o(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1770544347);
            boolean z15 = i17 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ks1.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41652k0.m131249p(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, null, strM130407J, null, null, null, null, 0, false, null, function0, (Function0) objMo12199O2, null, interfaceC3048a2, 0, 0, 5114);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41652k0.m131250q(str, str3, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m131248o(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m131249p(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m131250q(String str, String str2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131247n(str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m131251r(List<AbstractC60918b.c> list, @NotNull final C55985e viewModel, @NotNull final C76257d clickProvider, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<AbstractC60918b.c> list2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2092292270);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            list2 = list;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2092292270, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageItems (AttachmentImageItems.kt:39)");
            }
            list2 = list;
            C41673r0.m131369h(list2, null, z14 ? EnumC68130c.f272518g : EnumC68130c.f272517f, C76975c.m241308e(-1963440639, true, new b(viewModel, clickProvider), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 3072, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final List<AbstractC60918b.c> list3 = list2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41652k0.m131252s(list3, viewModel, clickProvider, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m131252s(List list, C55985e c55985e, C76257d c76257d, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131251r(list, c55985e, c76257d, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m131253t(final boolean z14, final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1675997578);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1675997578, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentLoadingState (AttachmentImageItems.kt:105)");
            }
            if (z14) {
                C18422e0.m45866b(AbstractC68185j.e.f272781i, C1998d1.m7347j(Modifier.INSTANCE, interfaceC2006f1), null, interfaceC3048aMo12172C, AbstractC68185j.e.f272782j, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41652k0.m131254u(z14, interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m131254u(boolean z14, InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131253t(z14, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
