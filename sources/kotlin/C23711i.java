package kotlin;

import androidx.compose.material.C2744g3;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.utils.HotelDetailConstants;
import du3.C23268a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.ExternalDestinationAnalyticsData;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: MutationToast.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001ai\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aI\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/h3;", "snackBarError", "snackBarSuccess", "Landroidx/compose/material/f3;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "data", "Lke/l;", "analytics", "Lly1/f0;", "externalAnalytics", "actionLabel", "Lkotlin/Function0;", "", "onClick", "e", "(Lxv3/o0;Landroidx/compose/material/h3;Landroidx/compose/material/h3;Landroidx/compose/material/f3;Ljava/lang/String;Lke/l;Lly1/f0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "snackbarHostState", GrowthMobileProviderImpl.MESSAGE, "k", "(Lxv3/o0;Landroidx/compose/material/f3;Lkotlin/jvm/functions/Function0;Landroidx/compose/material/h3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "g", "(Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "i", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dz1.i */
/* loaded from: classes18.dex */
public final class C23711i {

    /* compiled from: MutationToast.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.MutationToastKt$DestinationMutationToast$1$1", m123675f = "MutationToast.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dz1.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f83077d;

        /* renamed from: e */
        public final /* synthetic */ ClientSideAnalytics f83078e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f83079f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f83080g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83078e = clientSideAnalytics;
            this.f83079f = interfaceC74590v;
            this.f83080g = externalDestinationAnalyticsData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f83078e, this.f83079f, this.f83080g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f83077d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideAnalytics clientSideAnalytics = this.f83078e;
            if (clientSideAnalytics != null) {
                C45622e0.m143640A1(this.f83079f, C45622e0.m143743q1(clientSideAnalytics), this.f83080g);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MutationToast.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.MutationToastKt$ShowDestinationToast$1$1", m123675f = "MutationToast.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dz1.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f83081d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f83082e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f83083f;

        /* renamed from: g */
        public final /* synthetic */ String f83084g;

        /* renamed from: h */
        public final /* synthetic */ String f83085h;

        /* renamed from: i */
        public final /* synthetic */ EnumC2739f3 f83086i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f83087j;

        /* compiled from: MutationToast.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.MutationToastKt$ShowDestinationToast$1$1$1", m123675f = "MutationToast.kt", m123676l = {71}, m123677m = "invokeSuspend")
        /* renamed from: dz1.i$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f83088d;

            /* renamed from: e */
            public final /* synthetic */ C2749h3 f83089e;

            /* renamed from: f */
            public final /* synthetic */ String f83090f;

            /* renamed from: g */
            public final /* synthetic */ String f83091g;

            /* renamed from: h */
            public final /* synthetic */ EnumC2739f3 f83092h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f83093i;

            /* compiled from: MutationToast.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: dz1.i$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89645a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f83094a;

                static {
                    int[] iArr = new int[EnumC2754i3.values().length];
                    try {
                        iArr[EnumC2754i3.Dismissed.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2754i3.ActionPerformed.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f83094a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2749h3 c2749h3, String str, String str2, EnumC2739f3 enumC2739f3, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f83089e = c2749h3;
                this.f83090f = str;
                this.f83091g = str2;
                this.f83092h = enumC2739f3;
                this.f83093i = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f83089e, this.f83090f, this.f83091g, this.f83092h, this.f83093i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f83088d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2749h3 c2749h3 = this.f83089e;
                    String str = this.f83090f;
                    String str2 = this.f83091g;
                    EnumC2739f3 enumC2739f3 = this.f83092h;
                    this.f83088d = 1;
                    obj = c2749h3.m10862d(str, str2, enumC2739f3, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                int i15 = C89645a.f83094a[((EnumC2754i3) obj).ordinal()];
                if (i15 != 1) {
                    if (i15 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f83093i.invoke();
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, String str, String str2, EnumC2739f3 enumC2739f3, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f83082e = interfaceC84103o0;
            this.f83083f = c2749h3;
            this.f83084g = str;
            this.f83085h = str2;
            this.f83086i = enumC2739f3;
            this.f83087j = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f83082e, this.f83083f, this.f83084g, this.f83085h, this.f83086i, this.f83087j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f83081d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f83082e, null, null, new a(this.f83083f, this.f83084g, this.f83085h, this.f83086i, this.f83087j, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69662e(@org.jetbrains.annotations.NotNull final xv3.InterfaceC84103o0 r18, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r19, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r20, @org.jetbrains.annotations.NotNull final androidx.compose.material.EnumC2739f3 r21, @org.jetbrains.annotations.NotNull final java.lang.String r22, ke.ClientSideAnalytics r23, ly1.ExternalDestinationAnalyticsData r24, java.lang.String r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C23711i.m69662e(xv3.o0, androidx.compose.material.h3, androidx.compose.material.h3, androidx.compose.material.f3, java.lang.String, ke.l, ly1.f0, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m69663f(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, C2749h3 c2749h32, EnumC2739f3 enumC2739f3, String str, ClientSideAnalytics clientSideAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, String str2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69662e(interfaceC84103o0, c2749h3, c2749h32, enumC2739f3, str, clientSideAnalytics, externalDestinationAnalyticsData, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m69664g(@NotNull C2749h3 snackbarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-750416657);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2749h3 = snackbarHostState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-750416657, i15, -1, "com.eg.shareduicomponents.destination.wishlist.MutationToast (MutationToast.kt:89)");
            }
            c2749h3 = snackbarHostState;
            C2744g3.m10834b(c2749h3, C3519q2.m15206a(Modifier.INSTANCE, "wishlistToastSuccess"), C23704b.f83043a.m69647a(), interfaceC3048aMo12172C, (i15 & 14) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dz1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23711i.m69665h(c2749h3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m69665h(C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69664g(c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m69666i(@NotNull C2749h3 snackbarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2012485463);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2749h3 = snackbarHostState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2012485463, i15, -1, "com.eg.shareduicomponents.destination.wishlist.MutationToastRetry (MutationToast.kt:103)");
            }
            c2749h3 = snackbarHostState;
            C2744g3.m10834b(c2749h3, C3519q2.m15206a(Modifier.INSTANCE, "wishlistToastError"), C23704b.f83043a.m69648b(), interfaceC3048aMo12172C, (i15 & 14) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dz1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23711i.m69667j(c2749h3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m69667j(C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69666i(c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0127  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69668k(@org.jetbrains.annotations.NotNull final xv3.InterfaceC84103o0 r18, @org.jetbrains.annotations.NotNull final androidx.compose.material.EnumC2739f3 r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2749h3 r21, @org.jetbrains.annotations.NotNull final java.lang.String r22, java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C23711i.m69668k(xv3.o0, androidx.compose.material.f3, kotlin.jvm.functions.Function0, androidx.compose.material.h3, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m69669l(InterfaceC84103o0 interfaceC84103o0, EnumC2739f3 enumC2739f3, Function0 function0, C2749h3 c2749h3, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m69668k(interfaceC84103o0, enumC2739f3, function0, c2749h3, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
