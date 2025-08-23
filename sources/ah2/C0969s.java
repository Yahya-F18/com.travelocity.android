package ah2;

import ah1.ChoreographyConfig;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import b22.AbstractC5880b;
import b22.C5886h;
import b22.InterfaceC5881c;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import dd3.EnumC21643f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lz2.C45717s;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import mo.RandomAccessOneQuery;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sl2.C69277r;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: GuestChoice.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u009e\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042%\b\u0002\u0010\u000b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001ad\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042#\u0010\u000b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b!\u0010\"\u001a3\u0010#\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0003¢\u0006\u0004\b#\u0010$¨\u0006&²\u0006\u000e\u0010%\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/jx2;", "productIdentifierInput", "", "guestChoiceDataAvailable", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "updateGuestChoiceDataAvailable", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lah1/d;", "choreographyConfig", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lkotlin/Function0;", "reviewDialogLauncher", "g", "(Landroidx/compose/ui/Modifier;Lmd0/jx2;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;Lmd0/u40;Lvz2/e;Lwz2/a;Luz2/f;Lah1/d;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "Luz2/d;", "Lmo/a$b;", "result", "h", "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "q", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "l", "(Luz2/d;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "shouldShowReviewsDialog", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.s */
/* loaded from: classes19.dex */
public final class C0969s {

    /* compiled from: GuestChoice.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>>> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f4803d;

        /* renamed from: e */
        public final /* synthetic */ ProductIdentifierInput f4804e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC78634e f4805f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f4806g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f4807h;

        public a(ContextInput contextInput, ProductIdentifierInput productIdentifierInput, AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f4803d = contextInput;
            this.f4804e = productIdentifierInput;
            this.f4805f = abstractC78634e;
            this.f4806g = enumC81214a;
            this.f4807h = enumC76865f;
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> m3037a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2075553600);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2075553600, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.GuestChoice.<anonymous> (GuestChoice.kt:60)");
            }
            InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC5625s0M26543g = C5886h.m26543g("guest-choice-v2", this.f4803d, this.f4804e, this.f4805f, false, this.f4806g, this.f4807h, interfaceC3048a, (AbstractC78634e.f322198a << 9) | 6, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC5625s0M26543g;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m3037a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: GuestChoice.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.s$b */
    public static final class b implements Function3<AbstractC76863d<? extends RandomAccessOneQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f4808d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f4809e;

        /* renamed from: f */
        public final /* synthetic */ Boolean f4810f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f4811g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f4812h;

        /* compiled from: GuestChoice.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ah2.s$b$a */
        public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f4813d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC76863d<RandomAccessOneQuery.Data> f4814e;

            /* renamed from: f */
            public final /* synthetic */ Boolean f4815f;

            /* renamed from: g */
            public final /* synthetic */ Function1<Boolean, Unit> f4816g;

            /* renamed from: h */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f4817h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Modifier modifier, AbstractC76863d<RandomAccessOneQuery.Data> abstractC76863d, Boolean bool, Function1<? super Boolean, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f4813d = modifier;
                this.f4814e = abstractC76863d;
                this.f4815f = bool;
                this.f4816g = function1;
                this.f4817h = function2;
            }

            /* renamed from: a */
            public final void m3039a(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1269728550, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.GuestChoice.<anonymous>.<anonymous> (GuestChoice.kt:75)");
                }
                C0969s.m3026h(this.f4813d, this.f4814e, this.f4815f, this.f4816g, this.f4817h, interfaceC3048a, AbstractC76863d.f311893d << 3, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                m3039a(modifier, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Modifier modifier, Boolean bool, Function1<? super Boolean, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f4808d = str;
            this.f4809e = modifier;
            this.f4810f = bool;
            this.f4811g = function1;
            this.f4812h = function2;
        }

        /* renamed from: a */
        public final void m3038a(AbstractC76863d<RandomAccessOneQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-69135556, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.GuestChoice.<anonymous> (GuestChoice.kt:71)");
            }
            C45717s.m144002m(null, null, this.f4808d, result, C76975c.m241308e(1269728550, true, new a(this.f4809e, result, this.f4810f, this.f4811g, this.f4812h), interfaceC3048a, 54), interfaceC3048a, (AbstractC76863d.f311893d << 9) | 24576 | ((i14 << 9) & 7168), 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends RandomAccessOneQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m3038a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GuestChoice.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"ah2/s$c", "Lb22/c;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.s$c */
    public static final class c implements InterfaceC5881c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1<AbstractC5880b> f4818a;

        public c(InterfaceC53449i1<AbstractC5880b> interfaceC53449i1) {
            this.f4818a = interfaceC53449i1;
        }

        @Override // b22.InterfaceC5881c
        public void onAction(AbstractC5880b action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.f4818a.setValue(action);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3025g(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r24, java.lang.Boolean r25, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r26, md0.ContextInput r27, vz2.AbstractC78634e r28, wz2.EnumC81214a r29, uz2.EnumC76865f r30, ah1.ChoreographyConfig r31, java.lang.String r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0969s.m3025g(androidx.compose.ui.Modifier, md0.jx2, java.lang.Boolean, kotlin.jvm.functions.Function1, md0.u40, vz2.e, wz2.a, uz2.f, ah1.d, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: h */
    public static final void m3026h(@NotNull final Modifier modifier, @NotNull final AbstractC76863d<RandomAccessOneQuery.Data> result, Boolean bool, @NotNull final Function1<? super Boolean, Unit> updateGuestChoiceDataAvailable, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> reviewDialogLauncher, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(updateGuestChoiceDataAvailable, "updateGuestChoiceDataAvailable");
        Intrinsics.checkNotNullParameter(reviewDialogLauncher, "reviewDialogLauncher");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1394676572);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(bool) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(updateGuestChoiceDataAvailable) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(reviewDialogLauncher) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                bool = Boolean.FALSE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1394676572, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.GuestChoice (GuestChoice.kt:97)");
            }
            interfaceC3048aMo12172C.mo12271u(-986763397);
            if (result instanceof AbstractC76863d.Error) {
                updateGuestChoiceDataAvailable.invoke(Boolean.FALSE);
            } else if (result instanceof AbstractC76863d.Loading) {
                m3035q(modifier, interfaceC3048aMo12172C, i16 & 14);
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                updateGuestChoiceDataAvailable.invoke(Boolean.valueOf(!((RandomAccessOneQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getRandomAccessOne().getRandomAccessOneContentResponse().m181547b().isEmpty()));
            }
            interfaceC3048aMo12172C.mo12262r();
            if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
                m3030l(result, modifier, reviewDialogLauncher, interfaceC3048aMo12172C, AbstractC76863d.f311893d | ((i16 >> 3) & 14) | ((i16 << 3) & 112) | ((i16 >> 6) & 896));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Boolean bool2 = bool;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0969s.m3029k(modifier, result, bool2, updateGuestChoiceDataAvailable, reviewDialogLauncher, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m3027i(Boolean bool) {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m3028j(Modifier modifier, ProductIdentifierInput productIdentifierInput, Boolean bool, Function1 function1, ContextInput contextInput, AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ChoreographyConfig choreographyConfig, String str, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m3025g(modifier, productIdentifierInput, bool, function1, contextInput, abstractC78634e, enumC81214a, enumC76865f, choreographyConfig, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m3029k(Modifier modifier, AbstractC76863d abstractC76863d, Boolean bool, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3026h(modifier, abstractC76863d, bool, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m3030l(AbstractC76863d<RandomAccessOneQuery.Data> abstractC76863d, final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final AbstractC76863d<RandomAccessOneQuery.Data> abstractC76863d2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1986577358);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC76863d2 = abstractC76863d;
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1986577358, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.GuestChoiceContent (GuestChoice.kt:146)");
            }
            interfaceC3048aMo12172C.mo12271u(-1242589326);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1242586479);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1242585036);
            if (m3033o(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(-1242581012);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ah2.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C0969s.m3031m(interfaceC53449i12, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C69277r.m216373d(null, null, function2, null, (Function0) objMo12199O3, interfaceC3048a2, (i15 & 896) | 24576, 11);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            abstractC76863d2 = abstractC76863d;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            C5886h.m26540d(C3519q2.m15206a(modifier, "GUEST_CHOICE_SUCCESS"), null, abstractC76863d2, new c(interfaceC53449i12), interfaceC3048a4, ((i15 << 6) & 896) | (AbstractC76863d.f311893d << 6), 2);
            interfaceC3048a3 = interfaceC3048a4;
            if (interfaceC53449i12.getValue() instanceof AbstractC5880b.OnLinkClick) {
                m3034p(interfaceC53449i1, true);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0969s.m3032n(abstractC76863d2, modifier, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m3031m(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m3034p(interfaceC53449i12, false);
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m3032n(AbstractC76863d abstractC76863d, Modifier modifier, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m3030l(abstractC76863d, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final boolean m3033o(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final void m3034p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final void m3035q(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1970985116);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1970985116, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.GuestChoiceLoadingState (GuestChoice.kt:119)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "GUEST_CHOICE_LOADING_STATE");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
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
            EnumC21643f enumC21643f = EnumC21643f.f74846d;
            C18449p0.m46231a(enumC21643f, null, null, interfaceC3048aMo12172C, 6, 6);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C18449p0.m46231a(enumC21643f, null, null, interfaceC3048aMo12172C, 6, 6);
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0969s.m3036r(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m3036r(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3035q(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
