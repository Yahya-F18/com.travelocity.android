package ks1;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2749h3;
import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C35489i1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ks1.C41666p;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import ns1.C55985e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28647b;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77018c;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import pc3.EnumC59867a;
import ps1.AbstractC60918b;
import ps1.PdfPageData;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import sb3.AbstractC68185j;
import sb3.EnumC68193r;
import tq1.C73952o;
import uq1.C76224j;
import ur1.C76257d;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: AttachmentDetailSheet.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a=\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0 H\u0003¢\u0006\u0004\b$\u0010%\u001aA\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010'0&2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0 H\u0003¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010+\u001a\u00020*H\u0003¢\u0006\u0004\b+\u0010,¨\u00060²\u0006\u000e\u0010-\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u000e\u0010/\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "isVisible", "Lps1/b$c;", "attachmentListItem", "Lns1/e;", "viewModel", "Lur1/d;", "clickProvider", "Lkotlin/Function0;", "", "onDismiss", Defaults.ABLY_VERSION_PARAM, "(ZLps1/b$c;Lns1/e;Lur1/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lps1/b$b;", "Landroidx/compose/material/h3;", "snackbarHostState", "r", "(ZLps1/b$b;Lns1/e;Lur1/d;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lps1/b;", "attachment", "t", "(Lps1/b;Landroidx/compose/runtime/a;I)V", "content", "n", "(ZLps1/b;Lns1/e;Lur1/d;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "", "fileName", "", "Lps1/f;", "pdfPages", "x", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lns1/e$a;", "onResult", "Lnd3/a;", "L", "(Lps1/b;Lns1/e;Lur1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "Ld/h;", "Landroid/net/Uri;", "I", "(Lps1/b;Lns1/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "Landroidx/compose/foundation/layout/f1;", "K", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "isImageLoading", "isLoadingVisible", "isLoading", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.p */
/* loaded from: classes18.dex */
public final class C41666p {

    /* compiled from: AttachmentDetailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f165614d;

        /* renamed from: e */
        public final /* synthetic */ C55985e f165615e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f165616f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C55985e c55985e, C2749h3 c2749h3) {
            this.f165614d = function2;
            this.f165615e = c55985e;
            this.f165616f = c2749h3;
        }

        /* renamed from: i */
        public static final boolean m131334i(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: k */
        public static final Unit m131335k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m131336m(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m131337h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-40553509, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDetailSheet.<anonymous> (AttachmentDetailSheet.kt:203)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c interfaceC3070cM12802e = companion2.m12802e();
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f165614d;
            C55985e c55985e = this.f165615e;
            C2749h3 c2749h3 = this.f165616f;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            function2.invoke(interfaceC3048a, 0);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c55985e.m174719B3(), null, null, null, interfaceC3048a, 0, 7);
            interfaceC3048a.mo12271u(1521285974);
            if (m131334i(interfaceC53426d3M242495c)) {
                interfaceC3048a.mo12271u(1521289876);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ks1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41666p.a.m131335k((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18422e0.m45866b(AbstractC68185j.d.f272779i, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), C71330i.m223057b(C9130R.string.conversation_attachment_download_started, interfaceC3048a, 0), interfaceC3048a, AbstractC68185j.d.f272780j, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1521303444);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ks1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41666p.a.m131336m((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46480b(c2024l.mo7508d(C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), companion2.m12799b()), c2749h3, EnumC68193r.f272842d, interfaceC3048a, 384, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m131337h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachmentDetailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C55985e f165617d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC60918b.b f165618e;

        /* compiled from: AttachmentDetailSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ks1.p$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC60918b.b f165619d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3<List<PdfPageData>> f165620e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC60918b.b bVar, InterfaceC53426d3<? extends List<PdfPageData>> interfaceC53426d3) {
                this.f165619d = bVar;
                this.f165620e = interfaceC53426d3;
            }

            /* renamed from: a */
            public final void m131341a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1494803263, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentDetailSheet.<anonymous>.<anonymous> (AttachmentDetailSheet.kt:126)");
                }
                C41666p.m131329x(this.f165619d.getFileName(), b.m131339h(this.f165620e), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m131341a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(C55985e c55985e, AbstractC60918b.b bVar) {
            this.f165617d = c55985e;
            this.f165618e = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final List<PdfPageData> m131339h(InterfaceC53426d3<? extends List<PdfPageData>> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* renamed from: g */
        public final void m131340g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1178679264, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentDetailSheet.<anonymous> (AttachmentDetailSheet.kt:123)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(this.f165617d.m174724y3(), null, null, null, interfaceC3048a, 0, 7);
            interfaceC3048a.mo12271u(-1298800154);
            if (!m131339h(interfaceC53426d3M242495c).isEmpty()) {
                C76224j.m238775e(null, false, 0.0f, 0.0f, 0.0f, false, false, false, false, false, false, null, null, C76975c.m241308e(1494803263, true, new a(this.f165618e, interfaceC53426d3M242495c), interfaceC3048a, 54), interfaceC3048a, 0, 3072, 8191);
            }
            interfaceC3048a.mo12262r();
            if (((Boolean) C77246a.m242495c(this.f165617d.m174718A3(), null, null, null, interfaceC3048a, 0, 7).getValue()).booleanValue()) {
                C41666p.m131325t(this.f165618e, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m131340g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachmentDetailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.p$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC60918b.c f165621d;

        public c(AbstractC60918b.c cVar) {
            this.f165621d = cVar;
        }

        /* renamed from: h */
        public static final boolean m131343h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: i */
        public static final void m131344i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: k */
        public static final Unit m131345k(InterfaceC53449i1 interfaceC53449i1) {
            m131344i(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m131346g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1747455546, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageDetailSheet.<anonymous> (AttachmentDetailSheet.kt:85)");
            }
            interfaceC3048a.mo12271u(1639455781);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1639457802);
            if (m131343h(interfaceC53449i1)) {
                C41666p.m131325t(this.f165621d, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            String url = this.f165621d.getUrl();
            String fileName = this.f165621d.getFileName();
            EnumC62201c enumC62201c = EnumC62201c.f247588f;
            interfaceC3048a.mo12271u(1639471654);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ks1.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41666p.c.m131345k(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C73952o.m233184q(url, fileName, null, null, false, false, null, null, null, enumC62201c, 0, false, true, (Function0) objMo12199O2, null, null, null, null, null, null, null, interfaceC3048a, 805527552, 3504, 0, 2082252);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m131346g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachmentDetailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.p$d */
    public static final class d implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PdfPageData f165622d;

        /* renamed from: e */
        public final /* synthetic */ List<PdfPageData> f165623e;

        public d(PdfPageData pdfPageData, List<PdfPageData> list) {
            this.f165622d = pdfPageData;
            this.f165623e = list;
        }

        /* renamed from: a */
        public final void m131347a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241628b0(semantics, new C77018c(this.f165622d.getIndex(), this.f165623e.size(), 1, 1));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m131347a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AttachmentDetailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.p$e */
    public static final class e implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f165624d;

        public e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f165624d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m131348a() {
            C41666p.m131294C(this.f165624d, false);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m131348a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ks1.p$f */
    public static final class f extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f165625d;

        /* renamed from: e */
        public final /* synthetic */ List f165626e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function1 function1, List list) {
            super(1);
            this.f165625d = function1;
            this.f165626e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f165625d.invoke(this.f165626e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: ks1.p$g */
    public static final class g extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f165627d;

        /* renamed from: e */
        public final /* synthetic */ List f165628e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List list, List list2) {
            super(4);
            this.f165627d = list;
            this.f165628e = list2;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            InterfaceC53449i1 interfaceC53449i1;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            PdfPageData pdfPageData = (PdfPageData) this.f165627d.get(i14);
            interfaceC3048a.mo12271u(-1407809237);
            Modifier modifierM7573h = C2043r1.m7573h(C2012h.m7455b(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b), null, 2, null), pdfPageData.getAspectRatio(), false, 2, null), 0.0f, 1, null);
            interfaceC3048a.mo12271u(1340065971);
            boolean zMo12268t = interfaceC3048a.mo12268t(pdfPageData) | interfaceC3048a.mo12203Q(this.f165628e);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(pdfPageData, this.f165628e);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-176350814);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-176348727);
            if (pdfPageData.getFileUri() != null) {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(pdfPageData.getFileUri(), false, null, false, 4, null);
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                interfaceC3048a.mo12271u(-176336150);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new e(interfaceC53449i12);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                interfaceC53449i1 = interfaceC53449i12;
                C18399a0.m45666b(remote, null, null, null, null, null, enumC62201c, 0, false, null, (Function0) objMo12199O3, null, null, interfaceC3048a, 1572864, 6, 7102);
            } else {
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-176331953);
            if (C41666p.m131293B(interfaceC53449i1)) {
                C18422e0.m45866b(AbstractC68185j.c.f272777i, null, null, interfaceC3048a, AbstractC68185j.c.f272778j, 6);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: AttachmentDetailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ks1.p$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function2<Context, Uri, Unit> {
        public h(Object obj) {
            super(2, obj, C76257d.class, "onAttachmentShareClick", "onAttachmentShareClick(Landroid/content/Context;Landroid/net/Uri;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Context context, Uri uri) {
            m131349r(context, uri);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m131349r(Context p04, Uri p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            ((C76257d) this.receiver).m238887b(p04, p14);
        }
    }

    /* renamed from: A */
    public static final Object m131292A(PdfPageData pdf) {
        Intrinsics.checkNotNullParameter(pdf, "pdf");
        return Boolean.valueOf(pdf.getFileUri() == null);
    }

    /* renamed from: B */
    public static final boolean m131293B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final void m131294C(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public static final Unit m131295D(String str, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131329x(str, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final C21024h<String, Uri> m131300I(final AbstractC60918b abstractC60918b, final C55985e c55985e, final Function1<? super C55985e.a, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-836288255);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-836288255, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.getDownloadLauncher (AttachmentDetailSheet.kt:323)");
        }
        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        C28647b c28647b = new C28647b(abstractC60918b.getMimeType());
        interfaceC3048a.mo12271u(1086674579);
        boolean z14 = true;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c55985e) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(abstractC60918b)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(context);
        if ((((i14 & 896) ^ 384) <= 256 || !interfaceC3048a.mo12268t(function1)) && (i14 & 384) != 256) {
            z14 = false;
        }
        boolean z15 = zMo12203Q | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: ks1.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C41666p.m131301J(c55985e, abstractC60918b, context, function1, (Uri) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C21024h<String, Uri> c21024hM61603a = C21019c.m61603a(c28647b, (Function1) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM61603a;
    }

    /* renamed from: J */
    public static final Unit m131301J(C55985e c55985e, AbstractC60918b abstractC60918b, Context context, Function1 function1, Uri uri) {
        if (uri != null) {
            c55985e.m174720C3(abstractC60918b, context, uri, function1);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final InterfaceC2006f1 m131302K(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1926807145);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1926807145, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.getSheetPadding (AttachmentDetailSheet.kt:340)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48340d4(interfaceC3048a, i15), c18518c.m48348e4(interfaceC3048a, i15), c18518c.m48356f4(interfaceC3048a, i15), c18518c.m48332c4(interfaceC3048a, i15));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7341d;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2 A[PHI: r10
  0x00e2: PHI (r10v12 ur1.d) = (r10v10 ur1.d), (r10v13 ur1.d) binds: [B:33:0x00e0, B:29:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013e  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<nd3.EGDSToolBarActionElement> m131303L(final ps1.AbstractC60918b r30, final ns1.C55985e r31, ur1.C76257d r32, final kotlin.jvm.functions.Function1<? super ns1.C55985e.a, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ks1.C41666p.m131303L(ps1.b, ns1.e, ur1.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):java.util.List");
    }

    /* renamed from: M */
    public static final Unit m131304M(C21024h c21024h, AbstractC60918b abstractC60918b) {
        c21024h.m77483a(abstractC60918b.getFileName());
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m131305N(C55985e c55985e, AbstractC60918b abstractC60918b, Context context, C76257d c76257d, Function1 function1) {
        c55985e.m174721F3(abstractC60918b, context, new h(c76257d), function1);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m131319n(final boolean z14, final AbstractC60918b abstractC60918b, final C55985e c55985e, final C76257d c76257d, final C2749h3 c2749h3, final Function0<Unit> function0, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        AbstractC60918b abstractC60918b2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(447220188);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            abstractC60918b2 = abstractC60918b;
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC60918b2) ? 32 : 16;
        } else {
            abstractC60918b2 = abstractC60918b;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55985e) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c76257d) : interfaceC3048aMo12172C.mo12203Q(c76257d) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(447220188, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDetailSheet (AttachmentDetailSheet.kt:170)");
            }
            interfaceC3048aMo12172C.mo12271u(1126789540);
            int i16 = 57344 & i15;
            boolean z15 = ((i15 & 458752) == 131072) | (i16 == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ks1.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41666p.m131320o(c2749h3, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
                final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                String fileName = abstractC60918b2.getFileName();
                String strM223057b = C71330i.m223057b(C9064R.string.toolbar_close_icon_content_description, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(1126817766);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (i16 == 16384) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: ks1.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41666p.m131321p(coroutineScope, c2749h3, context, (C55985e.a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87006f.m273044b(null, null, function02, new AbstractC7990d.f(fileName, function02, strM223057b, null, m131303L(abstractC60918b2, c55985e, c76257d, (Function1) objMo12199O3, interfaceC3048aMo12172C, (i15 >> 3) & 1022), null, false, C76975c.m241308e(-40553509, true, new a(function2, c55985e, c2749h3), interfaceC3048aMo12172C, 54), 40, null), true, false, interfaceC3048aMo12172C, (AbstractC7990d.f.f41048q << 9) | 221184, 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41666p.m131322q(z14, abstractC60918b, c55985e, c76257d, c2749h3, function0, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m131320o(C2749h3 c2749h3, Function0 function0) {
        InterfaceC2728d3 interfaceC2728d3M10860b = c2749h3.m10860b();
        if (interfaceC2728d3M10860b != null) {
            interfaceC2728d3M10860b.dismiss();
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m131321p(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, Context context, C55985e.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        result.m174728i(interfaceC84103o0, c2749h3, context);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m131322q(boolean z14, AbstractC60918b abstractC60918b, C55985e c55985e, C76257d c76257d, C2749h3 c2749h3, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m131319n(z14, abstractC60918b, c55985e, c76257d, c2749h3, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m131323r(final boolean z14, @NotNull final AbstractC60918b.b attachmentListItem, @NotNull final C55985e viewModel, @NotNull final C76257d clickProvider, @NotNull final C2749h3 snackbarHostState, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2105178586);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(attachmentListItem) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2105178586, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentDetailSheet (AttachmentDetailSheet.kt:114)");
            }
            m131319n(z14, attachmentListItem, viewModel, clickProvider, snackbarHostState, onDismiss, C76975c.m241308e(-1178679264, true, new b(viewModel, attachmentListItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 1572864 | (i15 & 112) | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (i15 & 458752));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41666p.m131324s(z14, attachmentListItem, viewModel, clickProvider, snackbarHostState, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m131324s(boolean z14, AbstractC60918b.b bVar, C55985e c55985e, C76257d c76257d, C2749h3 c2749h3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131323r(z14, bVar, c55985e, c76257d, c2749h3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m131325t(final AbstractC60918b abstractC60918b, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-228888906);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC60918b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-228888906, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentDocumentMetadata (AttachmentDetailSheet.kt:137)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), m131302K(interfaceC3048aMo12172C, 0));
            C2008g c2008g = C2008g.f10113a;
            float fM48264T5 = C18518c.f60317a.m48264T5(interfaceC3048aMo12172C, C18518c.f60318b);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7436q(fM48264T5, companion.m12806i()), companion.m12804g(), interfaceC3048aMo12172C, 48);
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
            AbstractC31158c abstractC31158cM190293d = abstractC60918b.m190293d(interfaceC3048aMo12172C, i15 & 14);
            EnumC59867a enumC59867a = EnumC59867a.f237980k;
            String fileName = abstractC60918b.getFileName();
            Long fileSize = abstractC60918b.getFileSize();
            String mimeType = abstractC60918b.getMimeType();
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            EnumC52076d enumC52076d = EnumC52076d.f208150g;
            C33519j.Companion companion3 = C33519j.INSTANCE;
            C35489i1.m105971g(abstractC31158cM190293d, enumC59867a, fileName, fileSize, mimeType, bVarM12804g, new AbstractC52073a.e(enumC52076d, null, companion3.m99525a(), null, 10, null), new AbstractC52073a.d(null, null, companion3.m99525a(), null, 11, null), interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 21) | (AbstractC52073a.e.f208129f << 18) | 196656, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41666p.m131326u(abstractC60918b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m131326u(AbstractC60918b abstractC60918b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131325t(abstractC60918b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m131327v(final boolean z14, @NotNull final AbstractC60918b.c attachmentListItem, @NotNull final C55985e viewModel, @NotNull final C76257d clickProvider, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-687296128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(attachmentListItem) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-687296128, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentImageDetailSheet (AttachmentDetailSheet.kt:75)");
            }
            interfaceC3048aMo12172C.mo12271u(127431377);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m131319n(z14, attachmentListItem, viewModel, clickProvider, (C2749h3) objMo12199O, onDismiss, C76975c.m241308e(-1747455546, true, new c(attachmentListItem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 1597440 | (i15 & 112) | (i15 & 896) | (i15 & 7168) | ((i15 << 3) & 458752));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41666p.m131328w(z14, attachmentListItem, viewModel, clickProvider, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m131328w(boolean z14, AbstractC60918b.c cVar, C55985e c55985e, C76257d c76257d, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m131327v(z14, cVar, c55985e, c76257d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m131329x(final String str, final List<PdfPageData> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(333920539);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(333920539, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.PdfFileViewer (AttachmentDetailSheet.kt:228)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-596285100);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ks1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41666p.m131330y(str, list, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C77028m.m241498f(modifierM7571f, false, (Function1) objMo12199O, 1, null), C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), "PdfViewerContainer");
            InterfaceC2006f1 interfaceC2006f1M131302K = m131302K(interfaceC3048aMo12172C, 0);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(-596271447);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ks1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41666p.m131331z(list, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a, null, interfaceC2006f1M131302K, false, fVarM7434o, null, null, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 234);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41666p.m131295D(str, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m131330y(String str, List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241646k0(semantics, str);
        C77035t.m241626a0(semantics, new C77017b(list.size(), 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m131331z(List list, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.mo7967j(list.size(), null, new f(new Function1() { // from class: ks1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C41666p.m131292A((PdfPageData) obj);
            }
        }, list), C76975c.m241306c(-632812321, true, new g(list, list)));
        return Unit.f159932a;
    }
}
