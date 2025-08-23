package jw1;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.foundation.C2654u;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import hw1.C33192f;
import iw1.InterfaceC35680d;
import java.util.List;
import jw1.C38331m;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88673l;
import kotlin.C88680n0;
import kotlin.C88693r1;
import kotlin.C88700u;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC88685p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p580rm.GetProfileBasicInformationFormQuery;
import rz2.C66892f0;
import rz2.C66903q;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileBasicInformationForm;
import tm.UniversalProfileBasicInformationSaveAction;
import tm.UniversalProfileBasicInformationSaveButton;
import tm.UniversalProfileCloseButton;
import tm.UniversalProfileInformationBasicForm;
import tw1.C74307f;
import tw1.InterfaceC74303b;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalProfileBasicInfoForm.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aU\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aQ\u0010\u001a\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010 \u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!\u001a\u001d\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010&\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b&\u0010%¨\u0006)²\u0006\u000e\u0010(\u001a\u00020'8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/nt4;", "universalProfileClientInfo", "Lmd0/qu4;", "universalProfileContext", "Ltw1/b;", "signInActionHandler", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Liw1/d;", "formActionHandler", "", PhoneLaunchActivity.TAG, "(Lmd0/u40;Lma/w0;Lmd0/qu4;Ltw1/b;Lwz2/a;Luz2/f;Liw1/d;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lrm/b$b;", "state", "Lzv1/p;", "onClickProvider", "Lkotlin/Function0;", "retry", "g", "(Ln0/d3;Ltw1/b;Lmd0/qu4;Lzv1/p;Liw1/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltm/s2;", "saveButton", "Ltz2/v;", "tracking", "o", "(Ltm/s2;Ltz2/v;)V", "Ltm/q8;", "formData", "q", "(Ltm/q8;Ltz2/v;)V", "p", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw1.m */
/* loaded from: classes18.dex */
public final class C38331m {

    /* compiled from: UniversalProfileBasicInfoForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.forms.basicInfoForm.UniversalProfileBasicInfoFormKt$UniversalProfileBasicInfoComponent$1$1", m123675f = "UniversalProfileBasicInfoForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jw1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f148094d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<GetProfileBasicInformationFormQuery.Data> f148095e;

        /* renamed from: f */
        public final /* synthetic */ GetProfileBasicInformationFormQuery f148096f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f148097g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f148098h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<GetProfileBasicInformationFormQuery.Data> interfaceC0087n, GetProfileBasicInformationFormQuery getProfileBasicInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f148095e = interfaceC0087n;
            this.f148096f = getProfileBasicInformationFormQuery;
            this.f148097g = enumC81214a;
            this.f148098h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f148095e, this.f148096f, this.f148097g, this.f148098h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f148094d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f148095e.mo241L2(this.f148096f, this.f148097g, this.f148098h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalProfileBasicInfoForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.forms.basicInfoForm.UniversalProfileBasicInfoFormKt$UniversalProfileBasicInfoComponent$2$1", m123675f = "UniversalProfileBasicInfoForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jw1.m$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f148099d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f148100e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f148101f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0087n<GetProfileBasicInformationFormQuery.Data> f148102g;

        /* renamed from: h */
        public final /* synthetic */ GetProfileBasicInformationFormQuery f148103h;

        /* renamed from: i */
        public final /* synthetic */ EnumC81214a f148104i;

        /* renamed from: j */
        public final /* synthetic */ EnumC76865f f148105j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC0087n<GetProfileBasicInformationFormQuery.Data> interfaceC0087n, GetProfileBasicInformationFormQuery getProfileBasicInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f148100e = interfaceC77835d;
            this.f148101f = interfaceC84103o0;
            this.f148102g = interfaceC0087n;
            this.f148103h = getProfileBasicInformationFormQuery;
            this.f148104i = enumC81214a;
            this.f148105j = enumC76865f;
        }

        /* renamed from: n */
        public static final Unit m114713n(InterfaceC0087n interfaceC0087n, GetProfileBasicInformationFormQuery getProfileBasicInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, C88680n0 c88680n0) {
            interfaceC0087n.mo241L2(getProfileBasicInformationFormQuery, enumC81214a, enumC76865f, true);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f148100e, this.f148101f, this.f148102g, this.f148103h, this.f148104i, this.f148105j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f148099d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f148100e;
            KClass kClassM123839c = Reflection.m123839c(C88680n0.class);
            InterfaceC84103o0 interfaceC84103o0 = this.f148101f;
            final InterfaceC0087n<GetProfileBasicInformationFormQuery.Data> interfaceC0087n = this.f148102g;
            final GetProfileBasicInformationFormQuery getProfileBasicInformationFormQuery = this.f148103h;
            final EnumC81214a enumC81214a = this.f148104i;
            final EnumC76865f enumC76865f = this.f148105j;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: jw1.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C38331m.b.m114713n(interfaceC0087n, getProfileBasicInformationFormQuery, enumC81214a, enumC76865f, (C88680n0) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114700f(md0.ContextInput r29, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.UniversalProfileClientInfoInput> r30, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r31, @org.jetbrains.annotations.NotNull final tw1.InterfaceC74303b r32, wz2.EnumC81214a r33, uz2.EnumC76865f r34, @org.jetbrains.annotations.NotNull final iw1.InterfaceC35680d r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw1.C38331m.m114700f(md0.u40, ma.w0, md0.qu4, tw1.b, wz2.a, uz2.f, iw1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final void m114701g(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<GetProfileBasicInformationFormQuery.Data>> state, @NotNull final InterfaceC74303b signInActionHandler, @NotNull final UniversalProfileContextInput universalProfileContext, @NotNull final InterfaceC88685p onClickProvider, @NotNull final InterfaceC35680d formActionHandler, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(signInActionHandler, "signInActionHandler");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(onClickProvider, "onClickProvider");
        Intrinsics.checkNotNullParameter(formActionHandler, "formActionHandler");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1899967466);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(signInActionHandler) : interfaceC3048aMo12172C.mo12203Q(signInActionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(universalProfileContext) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(onClickProvider) : interfaceC3048aMo12172C.mo12203Q(onClickProvider) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(formActionHandler) : interfaceC3048aMo12172C.mo12203Q(formActionHandler) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1899967466, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.basicInfoForm.UniversalProfileBasicInfoComponent (UniversalProfileBasicInfoForm.kt:300)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC76863d<GetProfileBasicInformationFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1841442068);
                C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048aMo12172C, 0);
                GetProfileBasicInformationFormQuery.TravelerInformationForm travelerInformationForm = ((GetProfileBasicInformationFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerInformationForm();
                if (travelerInformationForm.getUniversalProfileBasicInformationForm() != null) {
                    interfaceC3048aMo12172C.mo12271u(1841668523);
                    UniversalProfileBasicInformationForm universalProfileBasicInformationForm = travelerInformationForm.getUniversalProfileBasicInformationForm();
                    interfaceC3048aMo12172C.mo12271u(1167788289);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(universalProfileBasicInformationForm);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        UniversalProfileInformationBasicForm universalProfileInformationBasicForm = travelerInformationForm.getUniversalProfileBasicInformationForm().getBasicInformation().getUniversalProfileInformationBasicForm();
                        m114711q(universalProfileInformationBasicForm, tracking);
                        C38325g c38325g = new C38325g(universalProfileInformationBasicForm, universalProfileContext, new C38319a(new C33192f()), c0083jM209696u, formActionHandler, tracking);
                        interfaceC3048aMo12172C.mo12187I(c38325g);
                        objMo12199O = c38325g;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    ((C38325g) objMo12199O).m114691x(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else if (travelerInformationForm.getUniversalProfileSignInComponent() != null) {
                    interfaceC3048aMo12172C.mo12271u(1842710278);
                    C74307f.m234076f(travelerInformationForm.getUniversalProfileSignInComponent(), new C88700u(onClickProvider, tracking), signInActionHandler, C2654u.m10476a(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, (i15 << 3) & 896);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12271u(1843092322);
                    C88693r1.m278635g("User Account Profile", tracking, retry, interfaceC3048a2, ((i15 >> 9) & 896) | 6);
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                int i16 = i15;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048a2.mo12271u(1843350738);
                    C88673l.m278597b(null, interfaceC3048a2, 0, 1);
                    interfaceC3048a2.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048a2.mo12271u(1167778832);
                        interfaceC3048a2.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a2.mo12271u(1843435833);
                    interfaceC3048a2.mo12271u(1167844603);
                    if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                        interfaceC3048a2.mo12271u(1167847024);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                        interfaceC3048a2.mo12262r();
                        if (m114707m(interfaceC53449i1)) {
                            interfaceC3048a2.mo12271u(1167856453);
                            boolean z14 = (458752 & i16) == 131072;
                            Object objMo12199O3 = interfaceC3048a2.mo12199O();
                            if (z14 || objMo12199O3 == companion.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: jw1.j
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C38331m.m114702h(retry, interfaceC53449i1);
                                    }
                                };
                                interfaceC3048a2.mo12187I(objMo12199O3);
                            }
                            Function0 function0 = (Function0) objMo12199O3;
                            interfaceC3048a2.mo12262r();
                            interfaceC3048a2.mo12271u(1167852545);
                            Object objMo12199O4 = interfaceC3048a2.mo12199O();
                            if (objMo12199O4 == companion.m12453a()) {
                                objMo12199O4 = new Function0() { // from class: jw1.k
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C38331m.m114703i(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048a2.mo12187I(objMo12199O4);
                            }
                            interfaceC3048a2.mo12262r();
                            C90465s0.m278640b(function0, (Function0) objMo12199O4, interfaceC3048a2, 48);
                        }
                    }
                    interfaceC3048a2.mo12262r();
                    C88693r1.m278635g("User Account Profile", tracking, retry, interfaceC3048a2, ((i16 >> 9) & 896) | 6);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jw1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38331m.m114704j(state, signInActionHandler, universalProfileContext, onClickProvider, formActionHandler, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m114702h(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m114708n(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m114703i(InterfaceC53449i1 interfaceC53449i1) {
        m114708n(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m114704j(InterfaceC53426d3 interfaceC53426d3, InterfaceC74303b interfaceC74303b, UniversalProfileContextInput universalProfileContextInput, InterfaceC88685p interfaceC88685p, InterfaceC35680d interfaceC35680d, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114701g(interfaceC53426d3, interfaceC74303b, universalProfileContextInput, interfaceC88685p, interfaceC35680d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m114705k(InterfaceC0087n interfaceC0087n, GetProfileBasicInformationFormQuery getProfileBasicInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        interfaceC0087n.mo241L2(getProfileBasicInformationFormQuery, enumC81214a, enumC76865f, true);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m114706l(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, UniversalProfileContextInput universalProfileContextInput, InterfaceC74303b interfaceC74303b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC35680d interfaceC35680d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114700f(contextInput, abstractC46506w0, universalProfileContextInput, interfaceC74303b, enumC81214a, enumC76865f, interfaceC35680d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m114707m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m114708n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final void m114709o(UniversalProfileBasicInformationSaveButton universalProfileBasicInformationSaveButton, @NotNull InterfaceC74590v tracking) {
        UniversalProfileBasicInformationSaveAction.Analytic analytic;
        UniversalProfileBasicInformationSaveButton.Action action;
        UniversalProfileBasicInformationSaveAction universalProfileBasicInformationSaveAction;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = null;
        List<UniversalProfileBasicInformationSaveAction.Analytic> listM231593b = (universalProfileBasicInformationSaveButton == null || (action = universalProfileBasicInformationSaveButton.getAction()) == null || (universalProfileBasicInformationSaveAction = action.getUniversalProfileBasicInformationSaveAction()) == null) ? null : universalProfileBasicInformationSaveAction.m231593b();
        if (listM231593b != null && (analytic = (UniversalProfileBasicInformationSaveAction.Analytic) CollectionsKt.firstOrNull(listM231593b)) != null) {
            universalProfileAnalyticEvent = analytic.getUniversalProfileAnalyticEvent();
        }
        if (universalProfileAnalyticEvent != null) {
            C88643b.m278525a(universalProfileAnalyticEvent, tracking);
        }
    }

    /* renamed from: p */
    public static final void m114710p(@NotNull UniversalProfileInformationBasicForm formData, @NotNull InterfaceC74590v tracking) {
        UniversalProfileCloseButton universalProfileCloseButton;
        Intrinsics.checkNotNullParameter(formData, "formData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileInformationBasicForm.CloseButton closeButton = formData.getCloseButton();
        C88643b.m278527c((closeButton == null || (universalProfileCloseButton = closeButton.getUniversalProfileCloseButton()) == null) ? null : universalProfileCloseButton.getAction(), tracking);
    }

    /* renamed from: q */
    public static final void m114711q(@NotNull UniversalProfileInformationBasicForm formData, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(formData, "formData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C88643b.m278525a(formData.getImpression().getUniversalProfileAnalyticEvent(), tracking);
    }
}
