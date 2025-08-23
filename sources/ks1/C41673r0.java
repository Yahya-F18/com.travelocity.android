package ks1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import ge.EgdsButton;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import re.CommunicationCenterButton;
import re.CommunicationCenterMessageFragment;
import sa3.EnumC68130c;
import sa3.InterfaceC68132e;
import ur1.C76257d;
import wr1.C80804a;
import wr1.C80807d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82433c;
import xb3.EnumC82438h;

/* compiled from: AttachmentListItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aM\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"T", "", "attachments", "Landroidx/compose/foundation/layout/f1;", SpacingElement.JSON_PROPERTY_PADDING, "Lsa3/c;", "mainAxisAlignment", "Lkotlin/Function1;", "", "itemContent", "h", "(Ljava/util/List;Landroidx/compose/foundation/layout/f1;Lsa3/c;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lre/dh$a;", "attachment", "Lur1/d;", "clickProvider", "", "isInverse", "e", "(Lre/dh$a;Lur1/d;ZLandroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ks1.r0 */
/* loaded from: classes18.dex */
public final class C41673r0 {

    /* compiled from: AttachmentListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ks1.r0$a */
    public static final class a implements Function3<InterfaceC68132e, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<T> f165645d;

        /* renamed from: e */
        public final /* synthetic */ Function3<T, InterfaceC3048a, Integer, Unit> f165646e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends T> list, Function3<? super T, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f165645d = list;
            this.f165646e = function3;
        }

        /* renamed from: a */
        public final void m131372a(InterfaceC68132e EGDSFlexBox, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSFlexBox, "$this$EGDSFlexBox");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(838426011, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentsFlexBox.<anonymous> (AttachmentListItem.kt:44)");
            }
            Iterable iterable = this.f165645d;
            Function3<T, InterfaceC3048a, Integer, Unit> function3 = this.f165646e;
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                function3.invoke(it.next(), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC68132e interfaceC68132e, InterfaceC3048a interfaceC3048a, Integer num) {
            m131372a(interfaceC68132e, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m131366e(@NotNull final CommunicationCenterMessageFragment.Attachment attachment, @NotNull final C76257d clickProvider, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(clickProvider, "clickProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(66131387);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(attachment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(clickProvider) : interfaceC3048aMo12172C.mo12203Q(clickProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(66131387, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.message.AttachmentTextButton (AttachmentListItem.kt:55)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340252f, EnumC82433c.f340224f);
            CommunicationCenterButton.Button button = attachment.getCommunicationCenterButton().getButton();
            AbstractC82436f.Leading leading = new AbstractC82436f.Leading(C62963h.m195970k((button == null || (egdsButton = button.getEgdsButton()) == null) ? null : C80807d.m255702b(egdsButton), null, C18515R.drawable.icon__attach_file, interfaceC3048aMo12172C, 0, 1), null, 2, null);
            String strM255687a = C80804a.m255687a(attachment);
            Modifier modifierM7591z = C2043r1.m7591z(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48279V4(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            String strM255688b = C80804a.m255688b(attachment);
            interfaceC3048aMo12172C.mo12271u(-749152941);
            boolean zMo12203Q = ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(clickProvider))) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(attachment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ks1.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41673r0.m131367f(clickProvider, context, attachment);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45619h(tertiary, (Function0) objMo12199O, modifierM7591z, leading, strM255687a, null, z14, false, false, null, strM255688b, interfaceC3048aMo12172C, ((i15 << 12) & 3670016) | 6, 0, 928);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ks1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41673r0.m131368g(attachment, clickProvider, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m131367f(C76257d c76257d, Context context, CommunicationCenterMessageFragment.Attachment attachment) {
        String strM255689c = C80804a.m255689c(attachment);
        if (strM255689c == null) {
            strM255689c = "";
        }
        c76257d.m238886a(context, strM255689c);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m131368g(CommunicationCenterMessageFragment.Attachment attachment, C76257d c76257d, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m131366e(attachment, c76257d, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m131369h(final java.util.List<? extends T> r18, androidx.compose.foundation.layout.InterfaceC2006f1 r19, sa3.EnumC68130c r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ks1.C41673r0.m131369h(java.util.List, androidx.compose.foundation.layout.f1, sa3.c, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m131370i(List list, InterfaceC2006f1 interfaceC2006f1, EnumC68130c enumC68130c, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m131369h(list, interfaceC2006f1, enumC68130c, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m131371j(List list, InterfaceC2006f1 interfaceC2006f1, EnumC68130c enumC68130c, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m131369h(list, interfaceC2006f1, enumC68130c, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
