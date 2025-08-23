package el1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import du3.C23268a;
import ge.EgdsStandardLink;
import hm1.C32389a;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import re.BookingServicingClientActionFragment;
import re.BookingServicingRulesAndRestrictionsPresentation;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingRulesAndRestrictionsPresentation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a_\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lre/wb;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "callToActionOnClick", "onClickContinue", "onAction", "i", "(Lre/wb;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "o", "(Lre/wb;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lge/x7;", "Ltc3/j;", "s", "(Lge/x7;Landroidx/compose/runtime/a;I)Ltc3/j;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: el1.i */
/* loaded from: classes18.dex */
public final class C25037i {

    /* compiled from: BookingServicingRulesAndRestrictionsPresentation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.headsUpDialog.BookingServicingRulesAndRestrictionsPresentationKt$BookingServicingRulesAndRestrictionsPresentation$2$1", m123675f = "BookingServicingRulesAndRestrictionsPresentation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: el1.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f89996d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f89997e;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingRulesAndRestrictionsPresentation f89998f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f89997e = interfaceC74590v;
            this.f89998f = bookingServicingRulesAndRestrictionsPresentation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f89997e, this.f89998f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f89996d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f89997e, this.f89998f.getDisplayAnalytics().getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m74377i(@org.jetbrains.annotations.NotNull final re.BookingServicingRulesAndRestrictionsPresentation r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r30, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1191
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: el1.C25037i.m74377i(re.wb, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m74378j(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m74379k(BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String footerText = bookingServicingRulesAndRestrictionsPresentation.getFooterText();
        if (footerText == null) {
            footerText = "";
        }
        C77035t.m241632d0(semantics, footerText);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m74380l(List list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m74381m(FlightSearchCriteriaInput flightSearchCriteriaInput) {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m74382n(BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation, Modifier modifier, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m74377i(bookingServicingRulesAndRestrictionsPresentation, modifier, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m74383o(final re.BookingServicingRulesAndRestrictionsPresentation r19, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: el1.C25037i.m74383o(re.wb, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m74384p(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m74385q(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(C32389a.m95912f(uiLinkAction));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m74386r(BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m74383o(bookingServicingRulesAndRestrictionsPresentation, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: s */
    public static final AbstractC72106j m74387s(@NotNull EgdsStandardLink egdsStandardLink, InterfaceC3048a interfaceC3048a, int i14) {
        Icon icon;
        Intrinsics.checkNotNullParameter(egdsStandardLink, "<this>");
        interfaceC3048a.mo12271u(871444496);
        if (C3049b.m12463J()) {
            C3049b.m12472S(871444496, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.headsUpDialog.toLinkStyle (BookingServicingRulesAndRestrictionsPresentation.kt:122)");
        }
        EgdsStandardLink.LinkIcon linkIcon = egdsStandardLink.getLinkIcon();
        String token = (linkIcon == null || (icon = linkIcon.getIcon()) == null) ? null : icon.getToken();
        Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
        AbstractC72106j dVar = numM195972m != null ? new AbstractC72106j.d(egdsStandardLink.getText(), EnumC72105i.f289076g, false, true, numM195972m.intValue(), null, 32, null) : new AbstractC72106j.c(egdsStandardLink.getText(), EnumC72105i.f289076g, false, true, 0.0f, 0, null, 112, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return dVar;
    }
}
