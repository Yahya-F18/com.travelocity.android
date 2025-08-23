package js1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.text.input.C2400a;
import androidx.compose.foundation.text.input.C2402c;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C35465a1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C75355b;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ns1.C55989i;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import ps1.AttachmentUploadResponse;
import qs1.SendMessageModel;
import rc3.InterfaceC64044a;
import vr1.C78270g;

/* compiled from: SendMessage.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001am\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062<\u0010\u0011\u001a8\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/a0;", "sendMessageModel", "Landroidx/compose/material/h3;", "snackbarHostState", "Lns1/i;", "attachmentUploadViewModel", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", GrowthMobileProviderImpl.MESSAGE, "", "Lps1/e;", "validAttachments", "", "onClickSend", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lqs1/a0;Landroidx/compose/material/h3;Lns1/i;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: js1.v */
/* loaded from: classes18.dex */
public final class C37952v {

    /* compiled from: SendMessage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: js1.v$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C55989i f146001d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldState f146002e;

        /* renamed from: f */
        public final /* synthetic */ SendMessageModel f146003f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, List<AttachmentUploadResponse>, Unit> f146004g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C55989i c55989i, TextFieldState textFieldState, SendMessageModel sendMessageModel, Function2<? super String, ? super List<AttachmentUploadResponse>, Unit> function2) {
            this.f146001d = c55989i;
            this.f146002e = textFieldState;
            this.f146003f = sendMessageModel;
            this.f146004g = function2;
        }

        /* renamed from: h */
        public static final List<AttachmentUploadResponse> m113758h(InterfaceC53426d3<? extends List<AttachmentUploadResponse>> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* renamed from: i */
        public static final Unit m113759i(Function2 function2, String str, C55989i c55989i, TextFieldState textFieldState, InterfaceC53426d3 interfaceC53426d3) {
            function2.invoke(C78270g.m245881O(str), m113758h(interfaceC53426d3));
            c55989i.m174739s3();
            C2402c.m9081a(textFieldState);
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0078 A[PHI: r5
  0x0078: PHI (r5v1 androidx.compose.runtime.a) = (r5v0 androidx.compose.runtime.a), (r5v4 androidx.compose.runtime.a) binds: [B:13:0x0053, B:16:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m113760g(androidx.compose.runtime.InterfaceC3048a r17, int r18) throws android.content.res.Resources.NotFoundException {
            /*
                r16 = this;
                r0 = r16
                r1 = r18
                r2 = r1 & 3
                r3 = 2
                if (r2 != r3) goto L14
                boolean r2 = r17.mo12229d()
                if (r2 != 0) goto L10
                goto L14
            L10:
                r17.mo12256p()
                return
            L14:
                boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                if (r2 == 0) goto L23
                r2 = -1
                java.lang.String r3 = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.SendMessage.<anonymous>.<anonymous> (SendMessage.kt:45)"
                r4 = -1946507950(0xffffffff8bfaa552, float:-9.6545244E-32)
                androidx.compose.runtime.C3049b.m12472S(r4, r1, r2, r3)
            L23:
                ns1.i r1 = r0.f146001d
                aw3.s0 r1 = r1.m174743w3()
                r6 = 0
                r7 = 7
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = r17
                n0.d3 r13 = p662v4.C77246a.m242495c(r1, r2, r3, r4, r5, r6, r7)
                androidx.compose.foundation.text.input.TextFieldState r1 = r0.f146002e
                java.lang.CharSequence r1 = r1.m9047i()
                java.lang.String r10 = r1.toString()
                qs1.a0 r1 = r0.f146003f
                ge.m1 r14 = r1.getSendButton()
                r1 = 1894191637(0x70e71215, float:5.7210318E29)
                r5.mo12271u(r1)
                java.lang.String r1 = vr1.C78270g.m245881O(r10)
                int r1 = r1.length()
                r15 = 0
                if (r1 <= 0) goto L56
                goto L78
            L56:
                ns1.i r1 = r0.f146001d
                aw3.i r1 = r1.m174742v3()
                java.lang.Boolean r2 = java.lang.Boolean.FALSE
                r7 = 48
                r8 = 14
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = r17
                n0.d3 r1 = p662v4.C77246a.m242494b(r1, r2, r3, r4, r5, r6, r7, r8)
                r5 = r6
                java.lang.Object r1 = r1.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L7a
            L78:
                r1 = 1
                goto L7b
            L7a:
                r1 = r15
            L7b:
                r5.mo12262r()
                r2 = 1894198076(0x70e72b3c, float:5.7234644E29)
                r5.mo12271u(r2)
                kotlin.jvm.functions.Function2<java.lang.String, java.util.List<ps1.e>, kotlin.Unit> r2 = r0.f146004g
                boolean r2 = r5.mo12268t(r2)
                boolean r3 = r5.mo12268t(r10)
                r2 = r2 | r3
                boolean r3 = r5.mo12268t(r13)
                r2 = r2 | r3
                ns1.i r3 = r0.f146001d
                boolean r3 = r5.mo12203Q(r3)
                r2 = r2 | r3
                androidx.compose.foundation.text.input.TextFieldState r3 = r0.f146002e
                boolean r3 = r5.mo12268t(r3)
                r2 = r2 | r3
                kotlin.jvm.functions.Function2<java.lang.String, java.util.List<ps1.e>, kotlin.Unit> r9 = r0.f146004g
                ns1.i r11 = r0.f146001d
                androidx.compose.foundation.text.input.TextFieldState r12 = r0.f146002e
                java.lang.Object r0 = r5.mo12199O()
                if (r2 != 0) goto Lb6
                androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                java.lang.Object r2 = r2.m12453a()
                if (r0 != r2) goto Lbf
            Lb6:
                js1.u r8 = new js1.u
                r8.<init>()
                r5.mo12187I(r8)
                r0 = r8
            Lbf:
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                r5.mo12262r()
                js1.C37948r.m113750b(r14, r1, r0, r5, r15)
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto Ld0
                androidx.compose.runtime.C3049b.m12471R()
            Ld0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: js1.C37952v.a.m113760g(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m113760g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m113754c(@NotNull final Modifier modifier, @NotNull final SendMessageModel sendMessageModel, @NotNull final C2749h3 snackbarHostState, @NotNull final C55989i attachmentUploadViewModel, @NotNull final Function2<? super String, ? super List<AttachmentUploadResponse>, Unit> onClickSend, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(sendMessageModel, "sendMessageModel");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(attachmentUploadViewModel, "attachmentUploadViewModel");
        Intrinsics.checkNotNullParameter(onClickSend, "onClickSend");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1657931535);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sendMessageModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(attachmentUploadViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickSend) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1657931535, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.detail.SendMessage (SendMessage.kt:32)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7573h, c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), sendMessageModel.getFileUploadModel() == null ? InterfaceC3070c.INSTANCE.m12806i() : InterfaceC3070c.INSTANCE.m12798a(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            final TextFieldState textFieldStateM9082b = C2402c.m9082b(null, 0L, interfaceC3048aMo12172C, 0, 3);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1946507950, true, new a(attachmentUploadViewModel, textFieldStateM9082b, sendMessageModel, onClickSend), interfaceC3048aMo12172C, 54);
            if (sendMessageModel.getFileUploadModel() == null) {
                interfaceC3048aMo12172C.mo12271u(-968904225);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 2.0f, false, 2, null);
                String label = sendMessageModel.getLabel();
                String string = textFieldStateM9082b.m9047i().toString();
                String placeholder = sendMessageModel.getPlaceholder();
                InterfaceC64044a.a aVar = InterfaceC64044a.a.f255409a;
                Integer maxRows = sendMessageModel.getMaxRows();
                int minRows = sendMessageModel.getMinRows();
                interfaceC3048aMo12172C.mo12271u(-2109454964);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(textFieldStateM9082b);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: js1.s
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37952v.m113755d(textFieldStateM9082b, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C75355b.m236223b(label, modifierM7538e, string, placeholder, null, null, false, false, false, maxRows, minRows, aVar, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, InterfaceC64044a.a.f255410b << 3, 496);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-968215467);
                int i17 = i15 >> 3;
                C35465a1.m105922n(sendMessageModel, sendMessageModel.getFileUploadModel(), attachmentUploadViewModel, textFieldStateM9082b, snackbarHostState, interfaceC76973aM241308e, interfaceC3048aMo12172C, (i17 & 896) | (i17 & 14) | 196608 | ((i15 << 6) & 57344));
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: js1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37952v.m113756e(modifier, sendMessageModel, snackbarHostState, attachmentUploadViewModel, onClickSend, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m113755d(TextFieldState textFieldState, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C2400a c2400aM9056r = textFieldState.m9056r();
        try {
            c2400aM9056r.m9072h(0, textFieldState.m9047i().length(), value);
            textFieldState.m9042d(c2400aM9056r);
            textFieldState.m9044f();
            return Unit.f159932a;
        } catch (Throwable th4) {
            textFieldState.m9044f();
            throw th4;
        }
    }

    /* renamed from: e */
    public static final Unit m113756e(Modifier modifier, SendMessageModel sendMessageModel, C2749h3 c2749h3, C55989i c55989i, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m113754c(modifier, sendMessageModel, c2749h3, c55989i, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
