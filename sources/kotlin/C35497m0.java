package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2797q1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import java.util.List;
import kotlin.C35497m0;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77018c;
import p659v1.C77022g;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import ps1.AttachmentUploadResponse;
import qc3.AbstractC62206h;
import qs1.FileUploadModel;
import sb3.EnumC68178c;

/* compiled from: ConversationAttachmentCarousel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a9\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\f¨\u0006\u0012²\u0006\u000e\u0010\u0011\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lps1/e;", "attachments", "Lkotlin/Function1;", "", "onRemoveAttachment", "o", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "attachment", "i", "(Landroidx/compose/ui/Modifier;Lps1/e;Landroidx/compose/runtime/a;I)V", "k", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lps1/e;Landroidx/compose/runtime/a;I)V", "s", "", "showDocumentMetadata", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: is1.m0 */
/* loaded from: classes18.dex */
public final class C35497m0 {

    /* compiled from: ConversationAttachmentCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: is1.m0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AttachmentUploadResponse f135626d;

        public a(AttachmentUploadResponse attachmentUploadResponse) {
            this.f135626d = attachmentUploadResponse;
        }

        /* renamed from: h */
        private static final boolean m106033h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: i */
        private static final void m106034i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m106035k(InterfaceC53449i1 interfaceC53449i1) {
            m106034i(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m106036g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2038948571, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.CarouselItemCard.<anonymous> (ConversationAttachmentCarousel.kt:110)");
            }
            interfaceC3048a.mo12271u(-2059747810);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-2059745625);
            if (m106033h(interfaceC53449i1)) {
                C35497m0.m106027s(C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, padding), "AttachmentDocument"), this.f135626d, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            if (FileUploadModel.INSTANCE.m196108f(this.f135626d.getMediaType())) {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f135626d.getDownloadUrl(), false, null, false, 4, null);
                String strM130407J = C41405k.m130407J(this.f135626d.getFileName(), "_", " ", false, 4, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "AttachmentImage");
                interfaceC3048a.mo12271u(-2059722771);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: is1.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35497m0.a.m106035k(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18399a0.m45666b(remote, modifierM15206a, strM130407J, null, null, null, null, 0, false, null, (Function0) objMo12199O2, null, null, interfaceC3048a, 48, 6, 7160);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m106036g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConversationAttachmentCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is1.m0$b */
    public static final class b implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AttachmentUploadResponse> f135627d;

        /* renamed from: e */
        public final /* synthetic */ int f135628e;

        /* renamed from: f */
        public final /* synthetic */ String f135629f;

        public b(List<AttachmentUploadResponse> list, int i14, String str) {
            this.f135627d = list;
            this.f135628e = i14;
            this.f135629f = str;
        }

        /* renamed from: a */
        public final void m106037a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241628b0(semantics, new C77018c(1, 1, this.f135628e, this.f135627d.size()));
            C77035t.m241664t0(semantics, this.f135629f);
            C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m106037a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: is1.m0$c */
    public static final class c extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f135630d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list) {
            super(1);
            this.f135630d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f135630d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: is1.m0$d */
    public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f135631d;

        /* renamed from: e */
        public final /* synthetic */ List f135632e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f135633f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list, List list2, Function1 function1) {
            super(4);
            this.f135631d = list;
            this.f135632e = list2;
            this.f135633f = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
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
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            AttachmentUploadResponse attachmentUploadResponse = (AttachmentUploadResponse) this.f135631d.get(i14);
            interfaceC3048a.mo12271u(-1612804075);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c interfaceC3070cM12802e = companion.m12802e();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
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
            String strM223057b = C71330i.m223057b(C9130R.string.conv_ready_to_send, interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7587v = C2043r1.m7587v(C1998d1.m7348k(companion2, c18518c.m48112A5(interfaceC3048a, i17)), c18518c.m48127C4(interfaceC3048a, i17));
            interfaceC3048a.mo12271u(801194260);
            boolean zMo12203Q = ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32) | interfaceC3048a.mo12203Q(this.f135632e) | interfaceC3048a.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(this.f135632e, i14, strM223057b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35497m0.m106017i(C77028m.m241498f(modifierM7587v, false, (Function1) objMo12199O, 1, null), attachmentUploadResponse, interfaceC3048a, 0);
            C35497m0.m106019k(c2024l.mo7508d(companion2, companion.m12811n()), this.f135633f, attachmentUploadResponse, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: i */
    public static final void m106017i(final Modifier modifier, final AttachmentUploadResponse attachmentUploadResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(529637346);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentUploadResponse) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(529637346, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.CarouselItemCard (ConversationAttachmentCarousel.kt:103)");
            }
            C18436j.m46022l(true, false, modifier, null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(-2038948571, true, new a(attachmentUploadResponse), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 6) & 896) | 196662, 48, 2008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35497m0.m106018j(modifier, attachmentUploadResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m106018j(Modifier modifier, AttachmentUploadResponse attachmentUploadResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106017i(modifier, attachmentUploadResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m106019k(final Modifier modifier, final Function1<? super AttachmentUploadResponse, Unit> function1, final AttachmentUploadResponse attachmentUploadResponse, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(480503617);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentUploadResponse) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(480503617, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.CloseAttachmentButton (ConversationAttachmentCarousel.kt:143)");
            }
            interfaceC3048aMo12172C.mo12271u(-1898766744);
            int i16 = i15 & 112;
            boolean zMo12203Q = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(attachmentUploadResponse);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: is1.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35497m0.m106020l(function1, attachmentUploadResponse);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            int iM241445a = C77024i.INSTANCE.m241445a();
            String strM223057b = C71330i.m223057b(C9130R.string.remove_attachment, interfaceC3048aMo12172C, 0);
            C77024i c77024iM241438h = C77024i.m241438h(iM241445a);
            interfaceC3048aMo12172C.mo12271u(-1898760344);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(attachmentUploadResponse) | (i16 == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: is1.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35497m0.m106021m(function1, attachmentUploadResponse);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2797q1.m11118a(function0, C2258n.m8471d(modifier, false, strM223057b, c77024iM241438h, (Function0) objMo12199O2, 1, null), false, null, C35470c0.f135538a.m105963a(), interfaceC3048aMo12172C, 24576, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35497m0.m106022n(modifier, function1, attachmentUploadResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m106020l(Function1 function1, AttachmentUploadResponse attachmentUploadResponse) {
        function1.invoke(attachmentUploadResponse);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m106021m(Function1 function1, AttachmentUploadResponse attachmentUploadResponse) {
        function1.invoke(attachmentUploadResponse);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m106022n(Modifier modifier, Function1 function1, AttachmentUploadResponse attachmentUploadResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m106019k(modifier, function1, attachmentUploadResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m106023o(@NotNull final Modifier modifier, @NotNull final List<AttachmentUploadResponse> attachments, @NotNull final Function1<? super AttachmentUploadResponse, Unit> onRemoveAttachment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(onRemoveAttachment, "onRemoveAttachment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1309382983);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachments) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRemoveAttachment) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1309382983, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.ConversationAttachmentCarousel (ConversationAttachmentCarousel.kt:57)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 2, null);
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null);
            interfaceC3048aMo12172C.mo12271u(1393460116);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(attachments);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: is1.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35497m0.m106024p(attachments, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(1393466664);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(attachments) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: is1.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35497m0.m106025q(attachments, onRemoveAttachment, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7740b(modifierM241498f, null, interfaceC2006f1M7340c, false, null, null, null, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, Constants.SWIPE_THRESHOLD_VELOCITY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35497m0.m106026r(modifier, attachments, onRemoveAttachment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m106024p(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241626a0(semantics, new C77017b(1, list.size()));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m106025q(List list, Function1 function1, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyRow.mo7967j(list.size(), null, new c(list), C76975c.m241306c(-1091073711, true, new d(list, list, function1)));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m106026r(Modifier modifier, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106023o(modifier, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m106027s(final Modifier modifier, final AttachmentUploadResponse attachmentUploadResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1236242963);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentUploadResponse) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1236242963, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.FileAttachmentCarouselItem (ConversationAttachmentCarousel.kt:177)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7436q(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), companion.m12806i()), companion.m12804g(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C35489i1.m105971g(C18522g.f60324a.m48574v(interfaceC3048aMo12172C, C18522g.f60325b), EnumC59867a.f237977h, attachmentUploadResponse.getFileName(), Long.valueOf(attachmentUploadResponse.getFileSize()), attachmentUploadResponse.getMediaType(), companion.m12804g(), new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 18) | 196656, 128);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: is1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35497m0.m106028t(modifier, attachmentUploadResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m106028t(Modifier modifier, AttachmentUploadResponse attachmentUploadResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106027s(modifier, attachmentUploadResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
