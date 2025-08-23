package ky2;

import android.view.View;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p618te.VirtualAgentControlMessageSeparatorFragment;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import vx2.C78532p0;
import xv3.InterfaceC84103o0;

/* compiled from: MessageSeparator.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0016\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lte/g9;", "messageSeparator", "", "Lvx2/c0;", "chatParticipants", "", "isLastItem", "", "o", "(Lte/g9;Ljava/util/List;Ljava/lang/Boolean;Landroidx/compose/runtime/a;II)V", "", "Lte/g9$a;", "style", "i", "(Ljava/lang/String;Lte/g9$a;Ljava/lang/Boolean;Landroidx/compose/runtime/a;II)V", "l", "(Ljava/lang/String;Ljava/lang/Boolean;Landroidx/compose/runtime/a;II)V", "dateValue", "q", "(Ljava/lang/String;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "requestFocus", "g", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.i1 */
/* loaded from: classes2.dex */
public final class C42429i1 {

    /* compiled from: MessageSeparator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.MessageSeparatorKt$AccessibilityAnnouncer$1$1", m123675f = "MessageSeparator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ky2.i1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168339d;

        /* renamed from: e */
        public final /* synthetic */ String f168340e;

        /* renamed from: f */
        public final /* synthetic */ View f168341f;

        /* renamed from: g */
        public final /* synthetic */ boolean f168342g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, View view, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f168340e = str;
            this.f168341f = view;
            this.f168342g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f168340e, this.f168341f, this.f168342g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f168339d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String str = this.f168340e;
            if (str != null) {
                View view = this.f168341f;
                boolean z14 = this.f168342g;
                view.announceForAccessibility(str);
                if (z14) {
                    view.requestFocus();
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m133644g(final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1465356417);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1465356417, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.AccessibilityAnnouncer (MessageSeparator.kt:175)");
            }
            View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            interfaceC3048aMo12172C.mo12271u(-1943788889);
            int i18 = i16 & 14;
            boolean zMo12203Q = (i18 == 4) | interfaceC3048aMo12172C.mo12203Q(view) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(str, view, z14, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(str, (Function2) objMo12199O, interfaceC3048aMo12172C, i18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42429i1.m133645h(str, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m133645h(String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133644g(str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133646i(@org.jetbrains.annotations.NotNull final java.lang.String r40, final p618te.VirtualAgentControlMessageSeparatorFragment.Style r41, java.lang.Boolean r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42429i1.m133646i(java.lang.String, te.g9$a, java.lang.Boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m133647j(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m133648k(String str, VirtualAgentControlMessageSeparatorFragment.Style style, Boolean bool, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133646i(str, style, bool, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133649l(@org.jetbrains.annotations.NotNull final java.lang.String r27, java.lang.Boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42429i1.m133649l(java.lang.String, java.lang.Boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m133650m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m133651n(String str, Boolean bool, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133649l(str, bool, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5 A[PHI: r13
  0x00e5: PHI (r13v7 te.g9$a) = (r13v6 te.g9$a), (r13v6 te.g9$a), (r13v9 te.g9$a) binds: [B:58:0x00c8, B:60:0x00ce, B:62:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133652o(@org.jetbrains.annotations.NotNull final p618te.VirtualAgentControlMessageSeparatorFragment r11, java.util.List<vx2.ParticipantData> r12, java.lang.Boolean r13, androidx.compose.runtime.InterfaceC3048a r14, final int r15, final int r16) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42429i1.m133652o(te.g9, java.util.List, java.lang.Boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m133653p(VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment, List list, Boolean bool, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133652o(virtualAgentControlMessageSeparatorFragment, list, bool, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.time.ZonedDateTime] */
    /* renamed from: q */
    public static final String m133654q(String str) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDate localDateNow = LocalDate.now(zoneIdSystemDefault);
        LocalDate localDateMinusDays = localDateNow.minusDays(1L);
        try {
            LocalDate localDate = ZonedDateTime.parse(str).withZoneSameInstant(zoneIdSystemDefault).toLocalDate();
            if (localDate.isEqual(localDateNow)) {
                return C78532p0.f321752a.m246591p();
            }
            if (localDate.isEqual(localDateMinusDays)) {
                return C78532p0.f321752a.m246592q();
            }
            String str2 = localDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.getDefault()));
            Intrinsics.m123812g(str2);
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }
}
