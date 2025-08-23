package ks1;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import java.util.List;
import kotlin.C35489i1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ks1.C41686y;
import md3.AbstractC52073a;
import ns1.C55985e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77018c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import ps1.AbstractC60918b;
import pz2.C61719f;
import ur1.C76257d;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;

/* compiled from: AttachmentDocumentItems.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a/\u0010\b\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a?\u0010\u001e\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00002\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lps1/b$b;", "documentAttachmentList", "Lns1/e;", "viewModel", "Lur1/d;", "clickProvider", "", "l", "(Ljava/util/List;Lns1/e;Lur1/d;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "attachmentListItem", "Lkotlin/Function0;", "onClick", "j", "(Landroidx/compose/ui/Modifier;Lps1/b$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lh1/c;", IconElement.JSON_PROPERTY_ICON, "", "attachmentName", "", "fileSize", "mimeType", "h", "(Landroidx/compose/ui/Modifier;Lh1/c;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "T", "attachments", "Lkotlin/Function2;", "content", "n", "(Ljava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", "", "isSheetVisible", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.y */
/* loaded from: classes18.dex */
public final class C41686y {

    /* compiled from: AttachmentDocumentItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.y$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC60918b.b f165684d;

        public a(AbstractC60918b.b bVar) {
            this.f165684d = bVar;
        }

        /* renamed from: a */
        public final void m131398a(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(591595217, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentCard.<anonymous>.<anonymous> (AttachmentDocumentItems.kt:98)");
            }
            C41686y.m131385h(C2043r1.m7573h(C1998d1.m7347j(Modifier.INSTANCE, padding), 0.0f, 1, null), this.f165684d.m190293d(interfaceC3048a, 0), this.f165684d.getFileName(), this.f165684d.getFileSize(), this.f165684d.getMimeType(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m131398a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachmentDocumentItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.y$b */
    public static final class b implements Function4<AbstractC60918b.b, Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C55985e f165685d;

        /* renamed from: e */
        public final /* synthetic */ C76257d f165686e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f165687f;

        /* renamed from: g */
        public final /* synthetic */ boolean f165688g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f165689h;

        public b(C55985e c55985e, C76257d c76257d, C2749h3 c2749h3, boolean z14, InterfaceC84103o0 interfaceC84103o0) {
            this.f165685d = c55985e;
            this.f165686e = c76257d;
            this.f165687f = c2749h3;
            this.f165688g = z14;
            this.f165689h = interfaceC84103o0;
        }

        /* renamed from: k */
        private static final boolean m131402k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: m */
        private static final void m131403m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m131404n(InterfaceC53449i1 interfaceC53449i1) {
            m131403m(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m131405r(C55985e c55985e, boolean z14, final Context context, AbstractC60918b.b bVar, InterfaceC53449i1 interfaceC53449i1, final InterfaceC84103o0 interfaceC84103o0, final C2749h3 c2749h3) {
            m131403m(interfaceC53449i1, true);
            c55985e.m174722I3(z14, context, bVar, new Function1() { // from class: ks1.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C41686y.b.m131406v(interfaceC84103o0, c2749h3, context, (C55985e.a) obj);
                }
            });
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m131406v(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, Context context, C55985e.a error) {
            Intrinsics.checkNotNullParameter(error, "error");
            error.m174728i(interfaceC84103o0, c2749h3, context);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m131407i(final AbstractC60918b.b attachmentListItem, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            AbstractC60918b.b bVar;
            Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(attachmentListItem) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12268t(modifier) ? 32 : 16;
            }
            int i16 = i15;
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1115563390, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentItems.<anonymous> (AttachmentDocumentItems.kt:49)");
            }
            interfaceC3048a.mo12271u(976427740);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            boolean zM131402k = m131402k(interfaceC53449i1);
            C55985e c55985e = this.f165685d;
            C76257d c76257d = this.f165686e;
            C2749h3 c2749h3 = this.f165687f;
            interfaceC3048a.mo12271u(976438620);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ks1.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41686y.b.m131404n(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            int i17 = (i16 << 3) & 112;
            C41666p.m131323r(zM131402k, attachmentListItem, c55985e, c76257d, c2749h3, (Function0) objMo12199O2, interfaceC3048a, 221184 | i17);
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048a.mo12271u(976446907);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f165685d) | interfaceC3048a.mo12274v(this.f165688g) | interfaceC3048a.mo12203Q(context) | ((i16 & 14) == 4) | interfaceC3048a.mo12203Q(this.f165689h);
            final C55985e c55985e2 = this.f165685d;
            final boolean z14 = this.f165688g;
            final InterfaceC84103o0 interfaceC84103o0 = this.f165689h;
            final C2749h3 c2749h32 = this.f165687f;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                Object obj = new Function0() { // from class: ks1.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41686y.b.m131405r(c55985e2, z14, context, attachmentListItem, interfaceC53449i1, interfaceC84103o0, c2749h32);
                    }
                };
                bVar = attachmentListItem;
                interfaceC3048a.mo12187I(obj);
                objMo12199O3 = obj;
            } else {
                bVar = attachmentListItem;
            }
            interfaceC3048a.mo12262r();
            C41686y.m131387j(modifier, bVar, (Function0) objMo12199O3, interfaceC3048a, ((i16 >> 3) & 14) | i17);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC60918b.b bVar, Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m131407i(bVar, modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m131385h(final Modifier modifier, final AbstractC31158c abstractC31158c, final String str, final Long l14, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1740048811);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(abstractC31158c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(l14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1740048811, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentButton (AttachmentDocumentItems.kt:116)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48304Z(interfaceC3048aMo12172C, C18518c.f60318b)), companion.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C35489i1.m105971g(abstractC31158c, EnumC59867a.f237977h, str, l14, str2, companion.m12808k(), new AbstractC52073a.c(null, null, 0, null, 15, null), new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 196656 | (i15 & 896) | (i15 & 7168) | (i15 & 57344) | (AbstractC52073a.c.f208127f << 18) | (AbstractC52073a.b.f208126f << 21), 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41686y.m131386i(modifier, abstractC31158c, str, l14, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m131386i(Modifier modifier, AbstractC31158c abstractC31158c, String str, Long l14, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131385h(modifier, abstractC31158c, str, l14, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m131387j(final Modifier modifier, final AbstractC60918b.b bVar, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final int i16;
        final Function0<Unit> function02 = function0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-652177961);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bVar) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        int i17 = i15;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i16 = i14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-652177961, i17, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentCard (AttachmentDocumentItems.kt:86)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function02 = function0;
            i16 = i14;
            C18436j.m46022l(true, false, C2258n.m8471d(modifier, false, C71330i.m223057b(C9130R.string.conv_attachment_click_content_description, interfaceC3048aMo12172C, 0), C77024i.m241438h(C77024i.INSTANCE.m241445a()), function02, 1, null), function02, null, null, false, false, false, null, null, C76975c.m241308e(591595217, true, new a(bVar), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i17 << 3) & 7168) | 54, 48, 2032);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41686y.m131388k(modifier, bVar, function02, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m131388k(Modifier modifier, AbstractC60918b.b bVar, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131387j(modifier, bVar, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m131389l(final List<AbstractC60918b.b> list, @NotNull C55985e viewModel, @NotNull C76257d clickProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C55985e c55985e;
        final C76257d c76257d;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-413922284);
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
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c55985e = viewModel;
            c76257d = clickProvider;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-413922284, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentItems (AttachmentDocumentItems.kt:43)");
            }
            interfaceC3048aMo12172C.mo12271u(499856903);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            c55985e = viewModel;
            c76257d = clickProvider;
            m131391n(list, C76975c.m241308e(1115563390, true, new b(c55985e, c76257d, c2749h3, C61719f.m192516a(EnumC78671a.f322577u3, false, interfaceC3048aMo12172C, 6, 1), ((C53498u) objMo12199O2).getCoroutineScope()), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41686y.m131390m(list, c55985e, c76257d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m131390m(List list, C55985e c55985e, C76257d c76257d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131389l(list, c55985e, c76257d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final <T> void m131391n(final List<? extends T> list, final Function4<? super T, ? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1321336830);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function4) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1321336830, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentsColumnLayout (AttachmentDocumentItems.kt:139)");
            }
            List<? extends T> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C41686y.m131394q(list, function4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM7572g = C2043r1.m7572g(Modifier.INSTANCE, 0.5f);
            interfaceC3048aMo12172C.mo12271u(-1060334174);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ks1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41686y.m131395r(list, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7572g, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48352f0(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            interfaceC3048aMo12172C.mo12271u(-985481729);
            final int i16 = 0;
            for (T t14 : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(972688570);
                boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i16);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12283y || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ks1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41686y.m131392o(i16, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                function4.invoke(t14, C77028m.m241498f(companion2, false, (Function1) objMo12199O2, 1, null), interfaceC3048aMo12172C, Integer.valueOf((i15 << 3) & 896));
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ks1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41686y.m131393p(list, function4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m131392o(int i14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241628b0(semantics, new C77018c(i14, 1, 1, 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m131393p(List list, Function4 function4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131391n(list, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m131394q(List list, Function4 function4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131391n(list, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m131395r(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241626a0(semantics, new C77017b(list.size(), 1));
        return Unit.f159932a;
    }
}
