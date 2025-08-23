package ly1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2744g3;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import du3.C23268a;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;
import p183dn.WishlistToastButton;
import sb3.AbstractC68185j;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: DisplayWishlistMutationToast.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u001ar\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00022%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001av\u0010\u0019\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2#\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001ah\u0010\u001d\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aC\u0010\u001f\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u001f\u0010 \u001aC\u0010\"\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\u00152\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010$\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0015H\u0007¢\u0006\u0004\b$\u0010%\u001a\u000f\u0010&\u001a\u00020\fH\u0003¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Ltz2/v;", "tracking", "Luz2/d;", "Lwm/b$b;", "deleteMutationState", "Lwm/a$c;", "addMutationState", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "deeplink", "", "onSuccessClick", "Lkotlin/Function0;", "retryAction", "i", "(Ltz2/v;Luz2/d;Luz2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "state", "Lke/l;", "toastImpression", "Landroidx/compose/material/h3;", "snackbarHost", "Ldn/g9;", "toastDataProvider", "o", "(Luz2/d;Ltz2/v;Lke/l;Landroidx/compose/material/h3;Ldn/g9;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "toastData", "onClick", "u", "(Ldn/g9;Ltz2/v;Lke/l;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "q", "(Ldn/g9;Ltz2/v;Lke/l;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "snackbarHostState", "m", "(Ldn/g9;Ltz2/v;Lke/l;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "k", "(Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly1.c0 */
/* loaded from: classes18.dex */
public final class C45616c0 {

    /* compiled from: DisplayWishlistMutationToast.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.DisplayWishlistMutationToastKt$ShowToast$1$1", m123675f = "DisplayWishlistMutationToast.kt", m123676l = {159}, m123677m = "invokeSuspend")
    /* renamed from: ly1.c0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183205d;

        /* renamed from: e */
        public final /* synthetic */ ClientSideAnalytics f183206e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f183207f;

        /* renamed from: g */
        public final /* synthetic */ WishlistToast f183208g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f183209h;

        /* renamed from: i */
        public final /* synthetic */ ClientSideAnalytics f183210i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f183211j;

        /* compiled from: DisplayWishlistMutationToast.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ly1.c0$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89947a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f183212a;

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
                f183212a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, WishlistToast wishlistToast, Function0<Unit> function0, ClientSideAnalytics clientSideAnalytics2, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f183206e = clientSideAnalytics;
            this.f183207f = c2749h3;
            this.f183208g = wishlistToast;
            this.f183209h = function0;
            this.f183210i = clientSideAnalytics2;
            this.f183211j = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f183206e, this.f183207f, this.f183208g, this.f183209h, this.f183210i, this.f183211j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WishlistToastButton wishlistToastButton;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f183205d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ClientSideAnalytics clientSideAnalytics = this.f183206e;
                if (clientSideAnalytics != null) {
                    C45622e0.m143643B1(this.f183211j, clientSideAnalytics);
                }
                InterfaceC2728d3 interfaceC2728d3M10860b = this.f183207f.m10860b();
                if (interfaceC2728d3M10860b != null) {
                    interfaceC2728d3M10860b.dismiss();
                }
                C2749h3 c2749h3 = this.f183207f;
                String text = this.f183208g.getText();
                WishlistToast.Button button = this.f183208g.getButton();
                String primary = (button == null || (wishlistToastButton = button.getWishlistToastButton()) == null) ? null : wishlistToastButton.getPrimary();
                EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
                this.f183205d = 1;
                obj = c2749h3.m10862d(text, primary, enumC2739f3, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            int i15 = C89947a.f183212a[((EnumC2754i3) obj).ordinal()];
            if (i15 != 1) {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Function0<Unit> function0 = this.f183209h;
                if (function0 != null) {
                    function0.invoke();
                }
                ClientSideAnalytics clientSideAnalytics2 = this.f183210i;
                if (clientSideAnalytics2 != null) {
                    C45622e0.m143643B1(this.f183211j, clientSideAnalytics2);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143623i(@org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r19, final uz2.AbstractC76863d<p709wm.DeleteDestinationFromWishlistMutation.Data> r20, final uz2.AbstractC76863d<p709wm.AddDestinationToWishlistMutation.Data> r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ly1.C45616c0.m143623i(tz2.v, uz2.d, uz2.d, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m143624j(InterfaceC74590v interfaceC74590v, AbstractC76863d abstractC76863d, AbstractC76863d abstractC76863d2, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143623i(interfaceC74590v, abstractC76863d, abstractC76863d2, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m143625k(@NotNull C2749h3 snackbarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-955748444);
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
                C3049b.m12472S(-955748444, i15, -1, "com.eg.shareduicomponents.destination.common.MutationToast (DisplayWishlistMutationToast.kt:178)");
            }
            c2749h3 = snackbarHostState;
            C2744g3.m10834b(c2749h3, null, C45612b.f183188a.m143609a(), interfaceC3048aMo12172C, (i15 & 14) | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45616c0.m143626l(c2749h3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m143626l(C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143625k(c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0136  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143627m(final p183dn.WishlistToast r14, final tz2.InterfaceC74590v r15, final ke.ClientSideAnalytics r16, final androidx.compose.material.C2749h3 r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ly1.C45616c0.m143627m(dn.g9, tz2.v, ke.l, androidx.compose.material.h3, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m143628n(WishlistToast wishlistToast, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143627m(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m143629o(final AbstractC76863d<?> abstractC76863d, final InterfaceC74590v interfaceC74590v, final ClientSideAnalytics clientSideAnalytics, final C2749h3 c2749h3, final WishlistToast wishlistToast, final Function0<Unit> function0, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(295724177);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistToast) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(295724177, i15, -1, "com.eg.shareduicomponents.destination.common.ShowToastForState (DisplayWishlistMutationToast.kt:63)");
            }
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(-242924328);
                m143631q(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, interfaceC3048aMo12172C, ((i15 >> 12) & 14) | (i15 & 112) | (i15 & 896) | (i15 & 7168) | ((i15 >> 3) & 57344));
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-242618141);
                m143633s(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-242528985);
                int i16 = ((i15 >> 12) & 14) | (i15 & 112) | (i15 & 896) | (i15 & 7168);
                int i17 = i15 >> 3;
                m143635u(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, function1, interfaceC3048aMo12172C, i16 | (57344 & i17) | (i17 & 458752));
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (abstractC76863d != null) {
                    interfaceC3048aMo12172C.mo12271u(-1393310482);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-242192015);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45616c0.m143630p(abstractC76863d, interfaceC74590v, clientSideAnalytics, c2749h3, wishlistToast, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m143630p(AbstractC76863d abstractC76863d, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, WishlistToast wishlistToast, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143629o(abstractC76863d, interfaceC74590v, clientSideAnalytics, c2749h3, wishlistToast, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m143631q(WishlistToast wishlistToast, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        final C2749h3 c2749h32;
        final ClientSideAnalytics clientSideAnalytics2;
        final InterfaceC74590v interfaceC74590v2;
        final WishlistToast wishlistToast2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-96634060);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(wishlistToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            c2749h32 = c2749h3;
            clientSideAnalytics2 = clientSideAnalytics;
            interfaceC74590v2 = interfaceC74590v;
            wishlistToast2 = wishlistToast;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-96634060, i15, -1, "com.eg.shareduicomponents.destination.common.WishlistErrorMutationToast (DisplayWishlistMutationToast.kt:130)");
            }
            if (wishlistToast != null) {
                m143625k(c2749h3, interfaceC3048aMo12172C, (i15 >> 9) & 14);
                m143627m(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, interfaceC3048aMo12172C, i15 & 65534, 0);
                wishlistToast2 = wishlistToast;
                interfaceC74590v2 = interfaceC74590v;
                clientSideAnalytics2 = clientSideAnalytics;
                c2749h32 = c2749h3;
                function02 = function0;
            } else {
                function02 = function0;
                c2749h32 = c2749h3;
                clientSideAnalytics2 = clientSideAnalytics;
                interfaceC74590v2 = interfaceC74590v;
                wishlistToast2 = wishlistToast;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45616c0.m143632r(wishlistToast2, interfaceC74590v2, clientSideAnalytics2, c2749h32, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m143632r(WishlistToast wishlistToast, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143631q(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m143633s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1303697768);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1303697768, i14, -1, "com.eg.shareduicomponents.destination.common.WishlistLoadingSpinner (DisplayWishlistMutationToast.kt:189)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C2024l.f10204a.mo7508d(companion, companion2.m12802e()), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45616c0.m143634t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m143634t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143633s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m143635u(final WishlistToast wishlistToast, final InterfaceC74590v interfaceC74590v, final ClientSideAnalytics clientSideAnalytics, final C2749h3 c2749h3, final Function0<Unit> function0, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v2;
        ClientSideAnalytics clientSideAnalytics2;
        WishlistToast.Button button;
        WishlistToastButton wishlistToastButton;
        WishlistToastButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1324428076);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(wishlistToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 32 : 16;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 384) == 0) {
            clientSideAnalytics2 = clientSideAnalytics;
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics2) ? 256 : 128;
        } else {
            clientSideAnalytics2 = clientSideAnalytics;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1324428076, i15, -1, "com.eg.shareduicomponents.destination.common.WishlistSuccessMutationToast (DisplayWishlistMutationToast.kt:102)");
            }
            final String value = (wishlistToast == null || (button = wishlistToast.getButton()) == null || (wishlistToastButton = button.getWishlistToastButton()) == null || (action = wishlistToastButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
            if (wishlistToast != null) {
                m143625k(c2749h3, interfaceC3048aMo12172C, (i15 >> 9) & 14);
                interfaceC3048aMo12172C.mo12271u(-1052100067);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(value) | ((458752 & i15) == 131072) | ((57344 & i15) == 16384);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ly1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C45616c0.m143636v(value, function1, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m143627m(wishlistToast, interfaceC74590v2, clientSideAnalytics2, c2749h3, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & 8190, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45616c0.m143637w(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m143636v(String str, Function1 function1, Function0 function0) {
        if (str != null) {
            if (function1 != null) {
                function1.invoke(str);
            }
        } else if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m143637w(WishlistToast wishlistToast, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143635u(wishlistToast, interfaceC74590v, clientSideAnalytics, c2749h3, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
