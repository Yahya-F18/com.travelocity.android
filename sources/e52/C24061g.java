package e52;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d52.C21272c;
import du3.C23268a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cl0;
import md0.s11;
import md0.u41;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsActionButtonFragment;
import qr1.C62963h;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xb3.AbstractC82436f;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsActionButton.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Llq/q1;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Le52/h;", "actionHandler", "Lkotlin/Function0;", "", "dialogTrigger", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llq/q1;Landroidx/compose/ui/Modifier;Le52/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lxb3/f;", PhoneLaunchActivity.TAG, "(Llq/q1;Landroidx/compose/runtime/a;I)Lxb3/f;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.g */
/* loaded from: classes19.dex */
public final class C24061g {

    /* compiled from: FlightsActionButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.FlightsActionButtonKt$FlightsActionButton$1$1", m123675f = "FlightsActionButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: e52.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f84907d;

        /* renamed from: e */
        public final /* synthetic */ FlightsActionButtonFragment f84908e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f84909f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsActionButtonFragment flightsActionButtonFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84908e = flightsActionButtonFragment;
            this.f84909f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f84908e, this.f84909f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ClientSideAnalytics clientSideAnalytics;
            C23268a.m68194g();
            if (this.f84907d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsActionButtonFragment.Analytics analytics = this.f84908e.getAnalytics();
            if (analytics != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(this.f84909f, clientSideAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsActionButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.g$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f84910a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f84911b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f84912c;

        static {
            int[] iArr = new int[cl0.values().length];
            try {
                iArr[cl0.f189242g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cl0.f189243h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[cl0.f189244i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f84910a = iArr;
            int[] iArr2 = new int[s11.values().length];
            try {
                iArr2[s11.f199552g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[s11.f199553h.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f84911b = iArr2;
            int[] iArr3 = new int[u41.values().length];
            try {
                iArr3[u41.f202016g.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[u41.f202017h.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f84912c = iArr3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70879c(@org.jetbrains.annotations.NotNull final p415lq.FlightsActionButtonFragment r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final e52.C24064h r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24061g.m70879c(lq.q1, androidx.compose.ui.Modifier, e52.h, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m70880d(Function0 function0, InterfaceC74590v interfaceC74590v, FlightsActionButtonFragment flightsActionButtonFragment, AbstractC24049c abstractC24049c, C24064h c24064h, Function0 function02) {
        if (function0 != null) {
            C21272c.m62464c(interfaceC74590v, flightsActionButtonFragment.getClientAction().getClientActionFragment());
            function0.invoke();
        } else if (abstractC24049c != null) {
            c24064h.mo70884b(abstractC24049c);
        } else if (function02 != null) {
            function02.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m70881e(FlightsActionButtonFragment flightsActionButtonFragment, Modifier modifier, C24064h c24064h, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70879c(flightsActionButtonFragment, modifier, c24064h, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC82436f m70882f(@NotNull FlightsActionButtonFragment data, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC82436f leading;
        Icon icon;
        Icon icon2;
        Icon icon3;
        Icon icon4;
        Intrinsics.checkNotNullParameter(data, "data");
        interfaceC3048a.mo12271u(1719023498);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1719023498, i14, -1, "com.eg.shareduicomponents.flights.internal.iconPosition (FlightsActionButton.kt:79)");
        }
        u41 flightsButtonIconPosition = data.getFlightsButtonIconPosition();
        int i15 = flightsButtonIconPosition != null ? b.f84912c[flightsButtonIconPosition.ordinal()] : -1;
        String description = null;
        if (i15 == 1) {
            interfaceC3048a.mo12271u(749361093);
            FlightsActionButtonFragment.Icon icon5 = data.getIcon();
            String token = (icon5 == null || (icon2 = icon5.getIcon()) == null) ? null : icon2.getToken();
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                FlightsActionButtonFragment.Icon icon6 = data.getIcon();
                if (icon6 != null && (icon = icon6.getIcon()) != null) {
                    description = icon.getDescription();
                }
                leading = new AbstractC82436f.Leading(iIntValue, description);
            } else {
                leading = AbstractC82436f.d.f340245d;
            }
            interfaceC3048a.mo12262r();
        } else if (i15 != 2) {
            interfaceC3048a.mo12271u(-1499828353);
            interfaceC3048a.mo12262r();
            leading = AbstractC82436f.d.f340245d;
        } else {
            interfaceC3048a.mo12271u(749676580);
            FlightsActionButtonFragment.Icon icon7 = data.getIcon();
            String token2 = (icon7 == null || (icon4 = icon7.getIcon()) == null) ? null : icon4.getToken();
            Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048a, 0, 1);
            if (numM195972m2 != null) {
                int iIntValue2 = numM195972m2.intValue();
                FlightsActionButtonFragment.Icon icon8 = data.getIcon();
                if (icon8 != null && (icon3 = icon8.getIcon()) != null) {
                    description = icon3.getDescription();
                }
                leading = new AbstractC82436f.Trailing(iIntValue2, description);
            } else {
                leading = AbstractC82436f.d.f340245d;
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return leading;
    }
}
