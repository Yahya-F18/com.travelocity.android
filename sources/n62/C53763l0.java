package n62;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import hr.FlightsMerchHubLoadingQuery;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.p01;
import md0.qz0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubLoadingFragment;
import p415lq.FlightsAction;
import p415lq.FlightsActionableErrorMessaging;
import p62.PostAncillaryActionsModel;
import p62.PostAncillaryErrorDialogButtonModel;
import p62.PostAncillaryLoadedModel;
import p62.PostAncillaryMerchHubModel;
import p760y0.SnapshotStateMap;
import q22.AncillaryCardActions;
import uz2.AbstractC76863d;

/* compiled from: PostAncillaryMerchLoadingComponents.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001ag\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a_\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a[\u0010 \u001a\u00020\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00192\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\b \u0010!\u001aO\u0010%\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0007¢\u0006\u0004\b%\u0010&\u001a%\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lhr/c$b;", "state", "", "tripId", "", "refreshPostAncillaryCards", "Lq22/f;", "ancillaryCardSeatActions", "ancillaryCardBagActions", "Ly0/x;", "dialogState", "Lp62/c;", "postAncillaryErrorDialogButtonModel", "Lp62/b;", "postAncillaryMerchLoadingActions", "", "o", "(Ln0/d3;Ljava/lang/String;ZLq22/f;Lq22/f;Ly0/x;Lp62/c;Lp62/b;Landroidx/compose/runtime/a;I)V", "loadingActionsModel", "q", "(Ln0/d3;Ljava/lang/String;Lq22/f;Lq22/f;Ly0/x;Lp62/b;Lp62/c;Landroidx/compose/runtime/a;I)V", "", "throwable", "Lkotlin/Function0;", "errorButton", "Lkotlin/Function1;", "launchAirlineWebCallback", "secondaryErrorButton", "Llq/i2;", "flightsActionableErrorMessaging", "l", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Llq/i2;Landroidx/compose/runtime/a;II)V", "Lp62/f;", "postAncillaryLoadedModel", "footerSecondaryButtonClick", "h", "(Ljava/lang/String;Lp62/f;Ly0/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lmd0/p01;", "s", "(Ln0/d3;)Ljava/util/List;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.l0 */
/* loaded from: classes19.dex */
public final class C53763l0 {

    /* compiled from: PostAncillaryMerchLoadingComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n62.l0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f215452a;

        static {
            int[] iArr = new int[qz0.values().length];
            try {
                iArr[qz0.f198775R.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qz0.f198776S.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[qz0.f198746A.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f215452a = iArr;
        }
    }

    /* renamed from: h */
    public static final void m168496h(@NotNull final String tripId, @NotNull final PostAncillaryLoadedModel postAncillaryLoadedModel, @NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull final Function0<Unit> footerSecondaryButtonClick, @NotNull final Function0<Unit> errorButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(postAncillaryLoadedModel, "postAncillaryLoadedModel");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(footerSecondaryButtonClick, "footerSecondaryButtonClick");
        Intrinsics.checkNotNullParameter(errorButton, "errorButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1640940917);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryLoadedModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(footerSecondaryButtonClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(errorButton) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1640940917, i16, -1, "com.eg.shareduicomponents.flights.postancillary.CallMerchHubLoadingQuery (PostAncillaryMerchLoadingComponents.kt:208)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            PostAncillaryMerchHubModel postAncillaryMerchHubModel = new PostAncillaryMerchHubModel(tripId, null, postAncillaryLoadedModel, new AbstractC76863d.Loading(null, null, 2, null), new AbstractC76863d.Loading(null, null, 2, null), null, null, errorButton);
            interfaceC3048aMo12172C.mo12271u(-1837322138);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function0() { // from class: n62.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53763l0.m168499k();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1837322010);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: n62.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53763l0.m168497i();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C53783v0.m168550p(companion, postAncillaryMerchHubModel, dialogState, footerSecondaryButtonClick, null, null, new PostAncillaryErrorDialogButtonModel(function0, (Function0) objMo12199O2, null, null), interfaceC3048a2, (i16 & 896) | 221190 | (i16 & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53763l0.m168498j(tripId, postAncillaryLoadedModel, dialogState, footerSecondaryButtonClick, errorButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m168497i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m168498j(String str, PostAncillaryLoadedModel postAncillaryLoadedModel, SnapshotStateMap snapshotStateMap, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168496h(str, postAncillaryLoadedModel, snapshotStateMap, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m168499k() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fc  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168500l(java.lang.Throwable r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, p415lq.FlightsActionableErrorMessaging r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n62.C53763l0.m168500l(java.lang.Throwable, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, lq.i2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m168501m(FlightsActionableErrorMessaging flightsActionableErrorMessaging, Function0 function0, Function0 function02, Function1 function1) {
        String value;
        int i14 = a.f215452a[flightsActionableErrorMessaging.getAction().getFlightsAction().getType().ordinal()];
        if (i14 == 1) {
            FlightsAction.RelativeURI relativeURI = flightsActionableErrorMessaging.getAction().getFlightsAction().getRelativeURI();
            if (relativeURI != null && (value = relativeURI.getValue()) != null && function1 != null) {
                function1.invoke(value);
            }
        } else if (i14 == 2) {
            function0.invoke();
        } else if (i14 != 3) {
            function02.invoke();
        } else {
            function02.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m168502n(Throwable th4, Function0 function0, Function1 function1, Function0 function02, FlightsActionableErrorMessaging flightsActionableErrorMessaging, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m168500l(th4, function0, function1, function02, flightsActionableErrorMessaging, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m168503o(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubLoadingQuery.Data>> state, @NotNull final String tripId, final boolean z14, @NotNull final AncillaryCardActions ancillaryCardSeatActions, @NotNull final AncillaryCardActions ancillaryCardBagActions, @NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, @NotNull final PostAncillaryActionsModel postAncillaryMerchLoadingActions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(ancillaryCardSeatActions, "ancillaryCardSeatActions");
        Intrinsics.checkNotNullParameter(ancillaryCardBagActions, "ancillaryCardBagActions");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(postAncillaryErrorDialogButtonModel, "postAncillaryErrorDialogButtonModel");
        Intrinsics.checkNotNullParameter(postAncillaryMerchLoadingActions, "postAncillaryMerchLoadingActions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(747717461);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(ancillaryCardSeatActions) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(ancillaryCardBagActions) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(postAncillaryMerchLoadingActions) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(747717461, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMerchPageLoadingCall (PostAncillaryMerchLoadingComponents.kt:39)");
            }
            AbstractC76863d<FlightsMerchHubLoadingQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1967528766);
                int i16 = i15;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                m168496h(tripId, new PostAncillaryLoadedModel(postAncillaryMerchLoadingActions.m186547e(), postAncillaryMerchLoadingActions.m186546d(), postAncillaryMerchLoadingActions.m186548f(), ancillaryCardSeatActions, ancillaryCardBagActions, null, null), dialogState, postAncillaryMerchLoadingActions.m186544b(), postAncillaryMerchLoadingActions.m186543a(), interfaceC3048a2, ((i16 >> 3) & 14) | ((i16 >> 9) & 896));
                interfaceC3048a2.mo12262r();
            } else {
                int i17 = i15;
                if (value instanceof AbstractC76863d.Success) {
                    interfaceC3048aMo12172C.mo12271u(1968509079);
                    interfaceC3048aMo12172C.mo12271u(-1876162317);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12209T(-1876161933, (InterfaceC53449i1) objMo12199O);
                    int i18 = i17 >> 3;
                    m168505q(state, tripId, ancillaryCardSeatActions, ancillaryCardBagActions, dialogState, postAncillaryMerchLoadingActions, postAncillaryErrorDialogButtonModel, interfaceC3048aMo12172C, (i17 & WebSocketProtocol.PAYLOAD_SHORT) | (i18 & 896) | (i18 & 7168) | (i18 & 57344) | (458752 & (i17 >> 6)) | (i17 & 3670016));
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12219Y();
                    interfaceC3048a2.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(-1876195058);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1969115408);
                    m168500l(((AbstractC76863d.Error) value).getThrowable(), postAncillaryMerchLoadingActions.m186543a(), null, postAncillaryMerchLoadingActions.m186547e(), null, interfaceC3048aMo12172C, 0, 20);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53763l0.m168504p(state, tripId, z14, ancillaryCardSeatActions, ancillaryCardBagActions, dialogState, postAncillaryErrorDialogButtonModel, postAncillaryMerchLoadingActions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m168504p(InterfaceC53426d3 interfaceC53426d3, String str, boolean z14, AncillaryCardActions ancillaryCardActions, AncillaryCardActions ancillaryCardActions2, SnapshotStateMap snapshotStateMap, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, PostAncillaryActionsModel postAncillaryActionsModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168503o(interfaceC53426d3, str, z14, ancillaryCardActions, ancillaryCardActions2, snapshotStateMap, postAncillaryErrorDialogButtonModel, postAncillaryActionsModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c1  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168505q(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<hr.FlightsMerchHubLoadingQuery.Data>> r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, @org.jetbrains.annotations.NotNull final q22.AncillaryCardActions r27, @org.jetbrains.annotations.NotNull final q22.AncillaryCardActions r28, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r29, @org.jetbrains.annotations.NotNull final p62.PostAncillaryActionsModel r30, @org.jetbrains.annotations.NotNull final p62.PostAncillaryErrorDialogButtonModel r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n62.C53763l0.m168505q(n0.d3, java.lang.String, q22.f, q22.f, y0.x, p62.b, p62.c, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: r */
    public static final Unit m168506r(InterfaceC53426d3 interfaceC53426d3, String str, AncillaryCardActions ancillaryCardActions, AncillaryCardActions ancillaryCardActions2, SnapshotStateMap snapshotStateMap, PostAncillaryActionsModel postAncillaryActionsModel, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168505q(interfaceC53426d3, str, ancillaryCardActions, ancillaryCardActions2, snapshotStateMap, postAncillaryActionsModel, postAncillaryErrorDialogButtonModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final List<p01> m168507s(@NotNull InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubLoadingQuery.Data>> interfaceC53426d3) {
        FlightsMerchHubLoadingQuery.FlightsMerchandising flightsMerchandising;
        FlightsMerchHubLoadingQuery.PagePresentation pagePresentation;
        FlightsMerchHubLoadingFragment flightsMerchHubLoadingFragment;
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<this>");
        FlightsMerchHubLoadingQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
        if (dataMo240752a == null || (flightsMerchandising = dataMo240752a.getFlightsMerchandising()) == null || (pagePresentation = flightsMerchandising.getPagePresentation()) == null || (flightsMerchHubLoadingFragment = pagePresentation.getFlightsMerchHubLoadingFragment()) == null) {
            return null;
        }
        return flightsMerchHubLoadingFragment.m113480a();
    }
}
