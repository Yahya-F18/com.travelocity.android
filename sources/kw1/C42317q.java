package kw1;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import du3.C23268a;
import hw1.C33192f;
import iw1.InterfaceC35679c;
import iw1.InterfaceC35680d;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88673l;
import kotlin.C88680n0;
import kotlin.C88683o0;
import kotlin.C88693r1;
import kotlin.C88700u;
import kotlin.C90423g0;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kw1.C42317q;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileContextInput;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p580rm.GetProfileContactInformationFormQuery;
import rz2.C66892f0;
import rz2.C66903q;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileCloseButton;
import tm.UniversalProfileContactInformationForm;
import tm.UniversalProfileContactInformationSaveAction;
import tm.UniversalProfileContactInformationSaveButton;
import tm.UniversalProfileInformationContactForm;
import tw1.C74307f;
import tw1.C74309h;
import tw1.InterfaceC74303b;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UniversalProfileContactInfoForm.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aU\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0018\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aA\u0010\u001f\u001a\u00020\u000f2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0016H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010%\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b)\u0010*\u001a\u001d\u0010+\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b+\u0010*¨\u0006.²\u0006\u000e\u0010-\u001a\u00020,8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/nt4;", "universalProfileClientInfo", "Lmd0/qu4;", "universalProfileContext", "Ltw1/b;", "signInActionHandler", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Liw1/d;", "formActionHandler", "", "i", "(Lmd0/u40;Lma/w0;Lmd0/qu4;Ltw1/b;Lwz2/a;Luz2/f;Liw1/d;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lrm/c$b;", "state", "Lkotlin/Function0;", "retry", "j", "(Ln0/d3;Ltw1/b;Lmd0/qu4;Liw1/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "showToast", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltm/o4;", "saveButton", "Ltz2/v;", "tracking", "r", "(Ltm/o4;Ltz2/v;)V", "Ltm/z8;", "formData", "t", "(Ltm/z8;Ltz2/v;)V", "s", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kw1.q */
/* loaded from: classes18.dex */
public final class C42317q {

    /* compiled from: UniversalProfileContactInfoForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoFormKt$ContactInfoSignalSubscribers$1$1", m123675f = "UniversalProfileContactInfoForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kw1.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f167848d;

        /* renamed from: e */
        public /* synthetic */ Object f167849e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f167850f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f167851g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f167852h;

        /* compiled from: UniversalProfileContactInfoForm.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoFormKt$ContactInfoSignalSubscribers$1$1$1$1", m123675f = "UniversalProfileContactInfoForm.kt", m123676l = {429}, m123677m = "invokeSuspend")
        /* renamed from: kw1.q$a$a, reason: collision with other inner class name */
        public static final class C89893a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f167853d;

            /* renamed from: e */
            public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f167854e;

            /* renamed from: f */
            public final /* synthetic */ C88683o0 f167855f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89893a(Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, C88683o0 c88683o0, Continuation<? super C89893a> continuation) {
                super(2, continuation);
                this.f167854e = function2;
                this.f167855f = c88683o0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89893a(this.f167854e, this.f167855f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f167853d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function2<String, Continuation<? super Unit>, Object> function2 = this.f167854e;
                    String toast = this.f167855f.getTopic().getToast();
                    this.f167853d = 1;
                    if (function2.invoke(toast, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89893a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC77835d interfaceC77835d, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f167850f = interfaceC77835d;
            this.f167851g = function2;
            this.f167852h = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: w */
        public static final Unit m133301w(InterfaceC84103o0 interfaceC84103o0, Function2 function2, C88683o0 c88683o0) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C89893a(function2, c88683o0, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m133302x(Function0 function0, C88680n0 c88680n0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f167850f, this.f167851g, this.f167852h, continuation);
            aVar.f167849e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f167848d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f167849e;
            InterfaceC77835d interfaceC77835d = this.f167850f;
            KClass kClassM123839c = Reflection.m123839c(C88683o0.class);
            final Function2<String, Continuation<? super Unit>, Object> function2 = this.f167851g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: kw1.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C42317q.a.m133301w(interfaceC84103o0, function2, (C88683o0) obj2);
                }
            }, 12, null);
            InterfaceC77835d interfaceC77835d2 = this.f167850f;
            KClass kClassM123839c2 = Reflection.m123839c(C88680n0.class);
            final Function0<Unit> function0 = this.f167852h;
            InterfaceC77835d.a.m244739a(interfaceC77835d2, kClassM123839c2, interfaceC84103o0, null, null, new Function1() { // from class: kw1.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C42317q.a.m133302x(function0, (C88680n0) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalProfileContactInfoForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoFormKt$UniversalProfileContactInfoComponent$1$1", m123675f = "UniversalProfileContactInfoForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kw1.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f167856d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<GetProfileContactInformationFormQuery.Data> f167857e;

        /* renamed from: f */
        public final /* synthetic */ GetProfileContactInformationFormQuery f167858f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f167859g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f167860h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<GetProfileContactInformationFormQuery.Data> interfaceC0087n, GetProfileContactInformationFormQuery getProfileContactInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f167857e = interfaceC0087n;
            this.f167858f = getProfileContactInformationFormQuery;
            this.f167859g = enumC81214a;
            this.f167860h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f167857e, this.f167858f, this.f167859g, this.f167860h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f167856d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f167857e.mo241L2(this.f167858f, this.f167859g, this.f167860h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalProfileContactInfoForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", GrowthMobileProviderImpl.MESSAGE, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoFormKt$UniversalProfileContactInfoComponent$2$1", m123675f = "UniversalProfileContactInfoForm.kt", m123676l = {294}, m123677m = "invokeSuspend")
    /* renamed from: kw1.q$c */
    public static final class c extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f167861d;

        /* renamed from: e */
        public /* synthetic */ Object f167862e;

        /* renamed from: f */
        public final /* synthetic */ C2831w2 f167863f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2831w2 c2831w2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f167863f = c2831w2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f167863f, continuation);
            cVar.f167862e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f167861d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str = (String) this.f167862e;
                C2749h3 snackbarHostState = this.f167863f.getSnackbarHostState();
                this.f167861d = 1;
                if (C2749h3.m10859e(snackbarHostState, str, null, null, this, 6, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((c) create(str, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UniversalProfileContactInfoForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kw1.q$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<GetProfileContactInformationFormQuery.Data>> f167864d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74303b f167865e;

        /* renamed from: f */
        public final /* synthetic */ UniversalProfileContextInput f167866f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35680d f167867g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0087n<GetProfileContactInformationFormQuery.Data> f167868h;

        /* renamed from: i */
        public final /* synthetic */ GetProfileContactInformationFormQuery f167869i;

        /* renamed from: j */
        public final /* synthetic */ EnumC81214a f167870j;

        /* renamed from: k */
        public final /* synthetic */ EnumC76865f f167871k;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53426d3<? extends AbstractC76863d<GetProfileContactInformationFormQuery.Data>> interfaceC53426d3, InterfaceC74303b interfaceC74303b, UniversalProfileContextInput universalProfileContextInput, InterfaceC35680d interfaceC35680d, InterfaceC0087n<GetProfileContactInformationFormQuery.Data> interfaceC0087n, GetProfileContactInformationFormQuery getProfileContactInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f167864d = interfaceC53426d3;
            this.f167865e = interfaceC74303b;
            this.f167866f = universalProfileContextInput;
            this.f167867g = interfaceC35680d;
            this.f167868h = interfaceC0087n;
            this.f167869i = getProfileContactInformationFormQuery;
            this.f167870j = enumC81214a;
            this.f167871k = enumC76865f;
        }

        /* renamed from: h */
        public static final Unit m133304h(InterfaceC0087n interfaceC0087n, GetProfileContactInformationFormQuery getProfileContactInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            interfaceC0087n.mo241L2(getProfileContactInformationFormQuery, enumC81214a, enumC76865f, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m133305g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1538876670, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoComponent.<anonymous> (UniversalProfileContactInfoForm.kt:314)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, padding);
            InterfaceC53426d3<AbstractC76863d<GetProfileContactInformationFormQuery.Data>> interfaceC53426d3 = this.f167864d;
            InterfaceC74303b interfaceC74303b = this.f167865e;
            UniversalProfileContextInput universalProfileContextInput = this.f167866f;
            InterfaceC35680d interfaceC35680d = this.f167867g;
            final InterfaceC0087n<GetProfileContactInformationFormQuery.Data> interfaceC0087n = this.f167868h;
            final GetProfileContactInformationFormQuery getProfileContactInformationFormQuery = this.f167869i;
            final EnumC81214a enumC81214a = this.f167870j;
            final EnumC76865f enumC76865f = this.f167871k;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-2069471003);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087n) | interfaceC3048a.mo12203Q(getProfileContactInformationFormQuery) | interfaceC3048a.mo12268t(enumC81214a) | interfaceC3048a.mo12268t(enumC76865f);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kw1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42317q.d.m133304h(interfaceC0087n, getProfileContactInformationFormQuery, enumC81214a, enumC76865f);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C42317q.m133288j(interfaceC53426d3, interfaceC74303b, universalProfileContextInput, interfaceC35680d, (Function0) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m133305g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m133285g(@NotNull final Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> showToast, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1628347100);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(showToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1628347100, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.ContactInfoSignalSubscribers (UniversalProfileContactInfoForm.kt:419)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1576349566);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(showToast);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC77835d, showToast, retry, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kw1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42317q.m133286h(showToast, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m133286h(Function2 function2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133285g(function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133287i(md0.ContextInput r31, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.UniversalProfileClientInfoInput> r32, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r33, @org.jetbrains.annotations.NotNull final tw1.InterfaceC74303b r34, wz2.EnumC81214a r35, uz2.EnumC76865f r36, @org.jetbrains.annotations.NotNull final iw1.InterfaceC35680d r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kw1.C42317q.m133287i(md0.u40, ma.w0, md0.qu4, tw1.b, wz2.a, uz2.f, iw1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final void m133288j(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<GetProfileContactInformationFormQuery.Data>> state, @NotNull final InterfaceC74303b signInActionHandler, @NotNull final UniversalProfileContextInput universalProfileContext, @NotNull final InterfaceC35680d formActionHandler, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(signInActionHandler, "signInActionHandler");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(formActionHandler, "formActionHandler");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-859355490);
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
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(formActionHandler) : interfaceC3048aMo12172C.mo12203Q(formActionHandler) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-859355490, i15, -1, "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.UniversalProfileContactInfoComponent (UniversalProfileContactInfoForm.kt:335)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC76863d<GetProfileContactInformationFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(111063688);
                C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048aMo12172C, 0);
                GetProfileContactInformationFormQuery.TravelerInformationForm travelerInformationForm = ((GetProfileContactInformationFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerInformationForm();
                if (travelerInformationForm.getUniversalProfileContactInformationForm() != null) {
                    interfaceC3048aMo12172C.mo12271u(111287725);
                    UniversalProfileContactInformationForm universalProfileContactInformationForm = travelerInformationForm.getUniversalProfileContactInformationForm();
                    interfaceC3048aMo12172C.mo12271u(-1658977089);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(universalProfileContactInformationForm);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        UniversalProfileInformationContactForm universalProfileInformationContactForm = travelerInformationForm.getUniversalProfileContactInformationForm().getContactInformation().getUniversalProfileInformationContactForm();
                        m133298t(universalProfileInformationContactForm, tracking);
                        C42308h c42308h = new C42308h(universalProfileInformationContactForm, universalProfileContext, new C42302b(formActionHandler, new C33192f()), c0083jM209696u, formActionHandler, tracking);
                        interfaceC3048aMo12172C.mo12187I(c42308h);
                        objMo12199O = c42308h;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    ((C42308h) objMo12199O).m133275x(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else if (travelerInformationForm.getUniversalProfileSignInComponent() != null) {
                    interfaceC3048aMo12172C.mo12271u(112428928);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C74307f.m234076f(travelerInformationForm.getUniversalProfileSignInComponent(), new C88700u(new C74309h(signInActionHandler), tracking), signInActionHandler, C2654u.m10476a(interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 << 3) & 896);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12271u(112944582);
                    C88693r1.m278635g("User Account Profile", tracking, retry, interfaceC3048a2, ((i15 >> 6) & 896) | 6);
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048a2.mo12271u(113202998);
                    C88673l.m278597b(null, interfaceC3048a2, 0, 1);
                    interfaceC3048a2.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048a2.mo12271u(-1658986468);
                        interfaceC3048a2.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a2.mo12271u(113288093);
                    interfaceC3048a2.mo12271u(-1658913257);
                    if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                        interfaceC3048a2.mo12271u(-1658910836);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                        interfaceC3048a2.mo12262r();
                        if (m133294p(interfaceC53449i1)) {
                            interfaceC3048a2.mo12271u(-1658901407);
                            boolean z14 = (57344 & i15) == 16384;
                            Object objMo12199O3 = interfaceC3048a2.mo12199O();
                            if (z14 || objMo12199O3 == companion.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: kw1.l
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C42317q.m133289k(retry, interfaceC53449i1);
                                    }
                                };
                                interfaceC3048a2.mo12187I(objMo12199O3);
                            }
                            Function0 function0 = (Function0) objMo12199O3;
                            interfaceC3048a2.mo12262r();
                            interfaceC3048a2.mo12271u(-1658905315);
                            Object objMo12199O4 = interfaceC3048a2.mo12199O();
                            if (objMo12199O4 == companion.m12453a()) {
                                objMo12199O4 = new Function0() { // from class: kw1.m
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C42317q.m133290l(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048a2.mo12187I(objMo12199O4);
                            }
                            interfaceC3048a2.mo12262r();
                            C90465s0.m278640b(function0, (Function0) objMo12199O4, interfaceC3048a2, 48);
                        }
                    }
                    interfaceC3048a2.mo12262r();
                    C88693r1.m278635g("User Account Profile", tracking, retry, interfaceC3048a2, ((i15 >> 6) & 896) | 6);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kw1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42317q.m133291m(state, signInActionHandler, universalProfileContext, formActionHandler, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m133289k(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m133295q(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m133290l(InterfaceC53449i1 interfaceC53449i1) {
        m133295q(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m133291m(InterfaceC53426d3 interfaceC53426d3, InterfaceC74303b interfaceC74303b, UniversalProfileContextInput universalProfileContextInput, InterfaceC35680d interfaceC35680d, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133288j(interfaceC53426d3, interfaceC74303b, universalProfileContextInput, interfaceC35680d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m133292n(InterfaceC0087n interfaceC0087n, GetProfileContactInformationFormQuery getProfileContactInformationFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC35680d interfaceC35680d) {
        interfaceC0087n.mo241L2(getProfileContactInformationFormQuery, enumC81214a, enumC76865f, true);
        interfaceC35680d.handle(InterfaceC35679c.d.f136625a);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m133293o(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, UniversalProfileContextInput universalProfileContextInput, InterfaceC74303b interfaceC74303b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC35680d interfaceC35680d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133287i(contextInput, abstractC46506w0, universalProfileContextInput, interfaceC74303b, enumC81214a, enumC76865f, interfaceC35680d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final boolean m133294p(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: q */
    public static final void m133295q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public static final void m133296r(UniversalProfileContactInformationSaveButton universalProfileContactInformationSaveButton, @NotNull InterfaceC74590v tracking) {
        UniversalProfileContactInformationSaveAction.Analytic analytic;
        UniversalProfileContactInformationSaveButton.Action action;
        UniversalProfileContactInformationSaveAction universalProfileContactInformationSaveAction;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = null;
        List<UniversalProfileContactInformationSaveAction.Analytic> listM231431b = (universalProfileContactInformationSaveButton == null || (action = universalProfileContactInformationSaveButton.getAction()) == null || (universalProfileContactInformationSaveAction = action.getUniversalProfileContactInformationSaveAction()) == null) ? null : universalProfileContactInformationSaveAction.m231431b();
        if (listM231431b != null && (analytic = (UniversalProfileContactInformationSaveAction.Analytic) CollectionsKt.firstOrNull(listM231431b)) != null) {
            universalProfileAnalyticEvent = analytic.getUniversalProfileAnalyticEvent();
        }
        if (universalProfileAnalyticEvent != null) {
            C88643b.m278525a(universalProfileAnalyticEvent, tracking);
        }
    }

    /* renamed from: s */
    public static final void m133297s(@NotNull UniversalProfileInformationContactForm formData, @NotNull InterfaceC74590v tracking) {
        UniversalProfileCloseButton universalProfileCloseButton;
        Intrinsics.checkNotNullParameter(formData, "formData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileInformationContactForm.CloseButton closeButton = formData.getCloseButton();
        C88643b.m278527c((closeButton == null || (universalProfileCloseButton = closeButton.getUniversalProfileCloseButton()) == null) ? null : universalProfileCloseButton.getAction(), tracking);
    }

    /* renamed from: t */
    public static final void m133298t(@NotNull UniversalProfileInformationContactForm formData, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(formData, "formData");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C88643b.m278525a(formData.getImpression().getUniversalProfileAnalyticEvent(), tracking);
    }
}
