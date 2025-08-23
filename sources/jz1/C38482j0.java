package jz1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kz1.C42531b;
import lz1.C45698i;
import ma.AbstractC46506w0;
import md0.AtoChallengeValidationInput;
import md0.DirectFeedbackValuesInput;
import md0.GraphQLPairInput;
import md0.zg0;
import mz1.C53398b;
import mz1.C53402f;
import nz1.C56434m;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import oz1.C59116c;
import p005a3.C0149a;
import p658v0.C76975c;
import rz1.C66880a;
import rz2.C66892f0;
import sz1.C71246f;
import sz1.InterfaceC71244d;
import tn.DirectFeedbackPromptQuery;
import tn.DirectFeedbackSubmitMutation;
import uz2.AbstractC76863d;

/* compiled from: DirectFeedbackDialog.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ac\u0010\u0012\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001ak\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aS\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ltn/a$d;", "state", "Lkotlin/Function0;", "", "onDismissRequest", "onSubmit", "Lkotlin/Function1;", "Lke/s3;", "onLinkClicked", "", "", "promptContext", "Lmd0/zg0;", "sheetType", "q", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Lmd0/zg0;Landroidx/compose/runtime/a;II)V", "p", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/Map;Lmd0/zg0;Landroidx/compose/runtime/a;II)V", "Ltn/a$e;", "data", "r", "(Ltn/a$e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Lmd0/zg0;Landroidx/compose/runtime/a;II)V", "l", "(Ltn/a$e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/util/Map;Lmd0/zg0;Landroidx/compose/runtime/a;I)V", "direct-feedback_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jz1.j0 */
/* loaded from: classes18.dex */
public final class C38482j0 {

    /* compiled from: DirectFeedbackDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz1.j0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DirectFeedbackPromptQuery.OnArkoseChallenge f148663d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f148664e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f148665f;

        /* compiled from: DirectFeedbackDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jz1.j0$a$a, reason: collision with other inner class name */
        public static final class C89874a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ DirectFeedbackPromptQuery.OnArkoseChallenge f148666d;

            /* renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f148667e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f148668f;

            /* JADX WARN: Multi-variable type inference failed */
            public C89874a(DirectFeedbackPromptQuery.OnArkoseChallenge onArkoseChallenge, Function1<? super String, Unit> function1, Function0<Unit> function0) {
                this.f148666d = onArkoseChallenge;
                this.f148667e = function1;
                this.f148668f = function0;
            }

            /* renamed from: a */
            public final void m115101a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-194561966, i14, -1, "com.eg.shareduicomponents.directfeedback.AutoSubmit.<anonymous>.<anonymous> (DirectFeedbackDialog.kt:338)");
                }
                C45698i.m143965g(this.f148666d.getApiKey(), new C42531b(this.f148667e, null, null, null, null, null, this.f148668f, null, null, null, 958, null), null, interfaceC3048a, 0, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m115101a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(DirectFeedbackPromptQuery.OnArkoseChallenge onArkoseChallenge, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            this.f148663d = onArkoseChallenge;
            this.f148664e = function1;
            this.f148665f = function0;
        }

        /* renamed from: a */
        public final void m115100a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(83040085, i14, -1, "com.eg.shareduicomponents.directfeedback.AutoSubmit.<anonymous> (DirectFeedbackDialog.kt:337)");
            }
            C53398b.m167322b(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), C76975c.m241308e(-194561966, true, new C89874a(this.f148663d, this.f148664e, this.f148665f), interfaceC3048a, 54), interfaceC3048a, 54, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m115100a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DirectFeedbackDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz1.j0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ zg0 f148669d;

        /* renamed from: e */
        public final /* synthetic */ DirectFeedbackPromptQuery.DirectFeedbackPromptById f148670e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f148671f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f148672g;

        /* renamed from: h */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f148673h;

        /* renamed from: i */
        public final /* synthetic */ Map<String, String> f148674i;

        /* compiled from: DirectFeedbackDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jz1.j0$b$a */
        public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ zg0 f148675d;

            /* renamed from: e */
            public final /* synthetic */ DirectFeedbackPromptQuery.DirectFeedbackPromptById f148676e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f148677f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f148678g;

            /* renamed from: h */
            public final /* synthetic */ Function1<UiLinkAction, Unit> f148679h;

            /* renamed from: i */
            public final /* synthetic */ Map<String, String> f148680i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(zg0 zg0Var, DirectFeedbackPromptQuery.DirectFeedbackPromptById directFeedbackPromptById, Function0<Unit> function0, Function0<Unit> function02, Function1<? super UiLinkAction, Unit> function1, Map<String, String> map) {
                this.f148675d = zg0Var;
                this.f148676e = directFeedbackPromptById;
                this.f148677f = function0;
                this.f148678g = function02;
                this.f148679h = function1;
                this.f148680i = map;
            }

            /* renamed from: a */
            public final void m115103a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
                int i15;
                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((i14 & 6) == 0) {
                    i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
                } else {
                    i15 = i14;
                }
                if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(119220024, i15, -1, "com.eg.shareduicomponents.directfeedback.DirectFeedbackDialog.<anonymous>.<anonymous> (DirectFeedbackDialog.kt:272)");
                }
                C56434m.m175755n(this.f148676e, ScrollKt.m6667f(this.f148675d == zg0.f207608g ? Modifier.INSTANCE : C2043r1.m7574i(C1995c2.m7303a(Modifier.INSTANCE), BoxWithConstraints.mo7531g()), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null), this.f148677f, this.f148678g, this.f148679h, this.f148680i, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
                m115103a(interfaceC2030n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(zg0 zg0Var, DirectFeedbackPromptQuery.DirectFeedbackPromptById directFeedbackPromptById, Function0<Unit> function0, Function0<Unit> function02, Function1<? super UiLinkAction, Unit> function1, Map<String, String> map) {
            this.f148669d = zg0Var;
            this.f148670e = directFeedbackPromptById;
            this.f148671f = function0;
            this.f148672g = function02;
            this.f148673h = function1;
            this.f148674i = map;
        }

        /* renamed from: a */
        public final void m115102a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1917935054, i14, -1, "com.eg.shareduicomponents.directfeedback.DirectFeedbackDialog.<anonymous> (DirectFeedbackDialog.kt:271)");
            }
            C2027m.m7517a(null, null, false, C76975c.m241308e(119220024, true, new a(this.f148669d, this.f148670e, this.f148671f, this.f148672g, this.f148673h, this.f148674i), interfaceC3048a, 54), interfaceC3048a, 3072, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m115102a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DirectFeedbackDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz1.j0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ zg0 f148681d;

        public c(zg0 zg0Var) {
            this.f148681d = zg0Var;
        }

        /* renamed from: a */
        public final void m115104a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1891390376, i14, -1, "com.eg.shareduicomponents.directfeedback.DirectFeedbackDialog.<anonymous> (DirectFeedbackDialog.kt:133)");
            }
            C59116c.m184978b(this.f148681d != zg0.f207608g ? C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null) : Modifier.INSTANCE, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m115104a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: l */
    public static final void m115085l(@NotNull final DirectFeedbackPromptQuery.DirectFeedbackPromptById data, @NotNull final Function0<Unit> function0, final Function0<Unit> function02, @NotNull final Map<String, String> promptContext, final zg0 zg0Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function03;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> onDismissRequest = function0;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(promptContext, "promptContext");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1382740272);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissRequest) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function02;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(promptContext) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(zg0Var) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1382740272, i16, -1, "com.eg.shareduicomponents.directfeedback.AutoSubmit (DirectFeedbackDialog.kt:300)");
            }
            final C71246f c71246f = new C71246f(C66892f0.m209675E(interfaceC3048aMo12172C, 0), C66892f0.m209696u(interfaceC3048aMo12172C, 0));
            DirectFeedbackPromptQuery.OnArkoseChallenge onArkoseChallengeM209661a = C66880a.m209661a(data);
            interfaceC3048aMo12172C.mo12271u(1785724222);
            int i17 = i16 & 112;
            boolean zMo12203Q = (i17 == 32) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(c71246f) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(promptContext);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function1 = new Function1() { // from class: jz1.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38482j0.m115086m(c71246f, data, promptContext, onDismissRequest, function03, (String) obj);
                    }
                };
                onDismissRequest = onDismissRequest;
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (onArkoseChallengeM209661a != null) {
                String title = data.getTitle();
                if (title == null) {
                    title = "";
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C53402f.m167330g(null, function0, new AbstractC7990d.e(title, onDismissRequest, null, null, null, null, true, C76975c.m241308e(83040085, true, new a(onArkoseChallengeM209661a, function12, onDismissRequest), interfaceC3048aMo12172C, 54), 60, null), zg0Var, interfaceC3048a2, (AbstractC7990d.e.f41035o << 6) | i17 | ((i16 >> 3) & 7168), 1);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                function12.invoke(null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jz1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38482j0.m115088o(data, function0, function02, promptContext, zg0Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m115086m(C71246f c71246f, DirectFeedbackPromptQuery.DirectFeedbackPromptById directFeedbackPromptById, Map map, Function0 function0, final Function0 function02, String str) {
        AbstractC46506w0 abstractC46506w0M146518b;
        if (str == null) {
            abstractC46506w0M146518b = AbstractC46506w0.INSTANCE.m146517a();
        } else {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            abstractC46506w0M146518b = companion.m146518b(new AtoChallengeValidationInput(companion.m146518b(str)));
        }
        String id4 = directFeedbackPromptById.getId();
        List listM123527n = C41063f.m123527n();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new GraphQLPairInput((String) entry.getKey(), (String) entry.getValue()));
        }
        InterfaceC71244d.a.m222895d(c71246f, id4, new DirectFeedbackValuesInput(abstractC46506w0M146518b, arrayList, listM123527n), new Function1() { // from class: jz1.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38482j0.m115087n(function02, (DirectFeedbackSubmitMutation.Data) obj);
            }
        }, null, null, 24, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m115087n(Function0 function0, DirectFeedbackSubmitMutation.Data result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getDirectFeedbackSubmit().m232608a().isEmpty() && function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m115088o(DirectFeedbackPromptQuery.DirectFeedbackPromptById directFeedbackPromptById, Function0 function0, Function0 function02, Map map, zg0 zg0Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115085l(directFeedbackPromptById, function0, function02, map, zg0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m115089p(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DirectFeedbackPromptQuery.Data>> state, Function0<Unit> function0, Function0<Unit> function02, @NotNull final Map<String, String> promptContext, final zg0 zg0Var, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function0<Unit> function03;
        final Function0<Unit> function04;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(promptContext, "promptContext");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(287863194);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(promptContext) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(zg0Var) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function04 = function0;
            function03 = function02;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1425919768);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jz1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38482j0.m115092s();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (i18 != 0) {
                function02 = null;
            }
            Function0<Unit> function05 = function02;
            if (C3049b.m12463J()) {
                C3049b.m12472S(287863194, i16, -1, "com.eg.shareduicomponents.directfeedback.DirectFeedbackDialog (DirectFeedbackDialog.kt:226)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(1425926570);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: jz1.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38482j0.m115093t(context, (UiLinkAction) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i19 = i16 << 3;
            int i24 = (i16 & 1022) | (57344 & i19) | (i19 & 458752);
            Function0<Unit> function06 = function0;
            m115090q(state, function06, function05, (Function1) objMo12199O2, promptContext, zg0Var, interfaceC3048aMo12172C, i24, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function03 = function05;
            function04 = function06;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jz1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38482j0.m115094u(state, function04, function03, promptContext, zg0Var, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0165  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115090q(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<tn.DirectFeedbackPromptQuery.Data>> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.String, java.lang.String> r27, final md0.zg0 r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jz1.C38482j0.m115090q(n0.d3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.util.Map, md0.zg0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115091r(@org.jetbrains.annotations.NotNull final tn.DirectFeedbackPromptQuery.DirectFeedbackPromptById r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.String, java.lang.String> r28, final md0.zg0 r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jz1.C38482j0.m115091r(tn.a$e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.util.Map, md0.zg0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m115092s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m115093t(Context context, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C0149a.startActivity(context, new Intent("android.intent.action.VIEW", Uri.parse(it.getResource().getUri().getValue())), null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m115094u(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, Map map, zg0 zg0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115089p(interfaceC53426d3, function0, function02, map, zg0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m115095v() {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m115096w(DirectFeedbackPromptQuery.DirectFeedbackPromptById directFeedbackPromptById, Function0 function0, Function0 function02, Function1 function1, Map map, zg0 zg0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115091r(directFeedbackPromptById, function0, function02, function1, map, zg0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m115097x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m115098y(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, Function1 function1, Map map, zg0 zg0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115090q(interfaceC53426d3, function0, function02, function1, map, zg0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m115099z(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, Function1 function1, Map map, zg0 zg0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115090q(interfaceC53426d3, function0, function02, function1, map, zg0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
