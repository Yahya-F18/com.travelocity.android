package ql1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import p061cj.BookingServicingPoliciesQuery;
import p211ej.InformationSectionFragment;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicePoliciesQuery.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u000e\u001a\u00020\f2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/p$e;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/e;", "cardHeadingStyle", "", "displayLoadingOverride", "Lkotlin/Function1;", "Lej/a0;", "", "onSuccess", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Landroidx/compose/ui/Modifier;Lmd3/e;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcj/p$a;", PhoneLaunchActivity.TAG, "(Lcj/p$a;)Lej/a0;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ql1.c */
/* loaded from: classes18.dex */
public final class C62609c {

    /* compiled from: BookingServicePoliciesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.policies.BookingServicePoliciesQueryKt$BookingServicePoliciesQuery$2$1$1", m123675f = "BookingServicePoliciesQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ql1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f249321d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InformationSectionFragment, Unit> f249322e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BookingServicingPoliciesQuery.Data>> f249323f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super InformationSectionFragment, Unit> function1, InterfaceC53426d3<? extends AbstractC76863d<BookingServicingPoliciesQuery.Data>> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f249322e = function1;
            this.f249323f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f249322e, this.f249323f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookingServicingPoliciesQuery.BookingServicingPolicies bookingServicingPolicies;
            BookingServicingPoliciesQuery.AdditionalInformationView additionalInformationView;
            BookingServicingPoliciesQuery.AdditionalInformation additionalInformation;
            C23268a.m68194g();
            if (this.f249321d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Function1<InformationSectionFragment, Unit> function1 = this.f249322e;
            BookingServicingPoliciesQuery.Data dataMo240752a = this.f249323f.getValue().mo240752a();
            function1.invoke((dataMo240752a == null || (bookingServicingPolicies = dataMo240752a.getBookingServicingPolicies()) == null || (additionalInformationView = bookingServicingPolicies.getAdditionalInformationView()) == null || (additionalInformation = additionalInformationView.getAdditionalInformation()) == null) ? null : C62609c.m194877f(additionalInformation));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0198  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m194874c(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p061cj.BookingServicingPoliciesQuery.Data>> r18, androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final md3.AbstractC52077e r20, boolean r21, kotlin.jvm.functions.Function1<? super p211ej.InformationSectionFragment, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ql1.C62609c.m194874c(n0.d3, androidx.compose.ui.Modifier, md3.e, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m194875d(InformationSectionFragment informationSectionFragment) {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m194876e(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, AbstractC52077e abstractC52077e, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m194874c(interfaceC53426d3, modifier, abstractC52077e, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final InformationSectionFragment m194877f(BookingServicingPoliciesQuery.AdditionalInformation additionalInformation) {
        BookingServicingPoliciesQuery.InformationSection informationSection;
        if (additionalInformation == null || (informationSection = additionalInformation.getInformationSection()) == null) {
            return null;
        }
        return informationSection.getInformationSectionFragment();
    }
}
