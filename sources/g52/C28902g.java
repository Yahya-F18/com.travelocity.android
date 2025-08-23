package g52;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import d52.C21272c;
import f52.FlightsDialogPresentationButtonData;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.oz0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ChangeFlightDialog.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\u0011*\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "visible", "Lg52/a;", "data", "isPrebundlePackages", "Lkotlin/Function1;", "Llq/p1;", "", "primaryOnClick", "secondaryOnClick", "Lkotlin/Function0;", "onDismiss", "e", "(Landroidx/compose/ui/Modifier;ZLg52/a;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onClick", "Lf52/a;", "j", "(Llq/p1;Lkotlin/jvm/functions/Function0;)Lf52/a;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g52.g */
/* loaded from: classes19.dex */
public final class C28902g {

    /* compiled from: ChangeFlightDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g52.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f107237a;

        static {
            int[] iArr = new int[oz0.values().length];
            try {
                iArr[oz0.f197376h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oz0.f197378j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[oz0.f197380l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f107237a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m86057e(androidx.compose.p019ui.Modifier r19, final boolean r20, @org.jetbrains.annotations.NotNull final g52.ChangeFlightDialogData r21, boolean r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p415lq.FlightsAction, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p415lq.FlightsAction, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g52.C28902g.m86057e(androidx.compose.ui.Modifier, boolean, g52.a, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m86058f(InterfaceC74590v interfaceC74590v, ChangeFlightDialogData changeFlightDialogData, Function1 function1) {
        C21272c.m62465d(interfaceC74590v, changeFlightDialogData.getChangeFlightAction());
        function1.invoke(changeFlightDialogData.getChangeFlightAction());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m86059g(InterfaceC74590v interfaceC74590v, ChangeFlightDialogData changeFlightDialogData, Function1 function1) {
        C21272c.m62465d(interfaceC74590v, changeFlightDialogData.getKeepFlightAction());
        function1.invoke(changeFlightDialogData.getKeepFlightAction());
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m86060h(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m86061i(Modifier modifier, boolean z14, ChangeFlightDialogData changeFlightDialogData, boolean z15, Function1 function1, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m86057e(modifier, z14, changeFlightDialogData, z15, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: j */
    public static final FlightsDialogPresentationButtonData m86062j(@NotNull FlightsAction flightsAction, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(flightsAction, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        String displayAction = flightsAction.getDisplayAction();
        int i14 = a.f107237a[flightsAction.getDisplayType().ordinal()];
        return new FlightsDialogPresentationButtonData(displayAction, i14 != 1 ? i14 != 2 ? i14 != 3 ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null) : new AbstractC82441k.Secondary(EnumC82438h.f340253g) : new AbstractC82441k.Primary(EnumC82438h.f340253g), onClick);
    }
}
