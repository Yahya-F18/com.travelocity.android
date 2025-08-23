package ow1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cv.UniversalProfileResponseLegal;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88673l;
import kotlin.C88693r1;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC88686p0;
import kotlin.InterfaceC88689q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.UniversalProfileAdditionalTravelerContextInput;
import md0.UniversalProfileClientInfoInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p028av.UniversalProfileLegalQuery;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileLegalContent;
import tm.UniversalProfileRedirectAction;
import tm.UniversalProfileStandardLink;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: Legal.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aG\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aC\u0010\u0017\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001d\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010#\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b#\u0010$¨\u0006'²\u0006\u000e\u0010&\u001a\u00020%8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/hs4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Lzv1/q0;", "actionHandler", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "j", "(Lmd0/u40;Lmd0/hs4;Lmd0/nt4;Lzv1/q0;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lav/a$b;", "state", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "retry", "n", "(Ln0/d3;Lzv1/q0;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcv/a;", "fragment", "Landroidx/compose/ui/Modifier;", "modifier", "m", "(Lcv/a;Lzv1/q0;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Ltm/r9$a;", "item", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Defaults.ABLY_VERSION_PARAM, "(Ltm/r9$a;ILandroidx/compose/ui/Modifier;Lzv1/q0;Ltz2/v;Landroidx/compose/runtime/a;I)V", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ow1.j */
/* loaded from: classes18.dex */
public final class C58458j {

    /* compiled from: Legal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.legal.LegalKt$Legal$1$1", m123675f = "Legal.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ow1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f232522d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<UniversalProfileLegalQuery.Data> f232523e;

        /* renamed from: f */
        public final /* synthetic */ UniversalProfileLegalQuery f232524f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f232525g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f232526h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<UniversalProfileLegalQuery.Data> interfaceC0087n, UniversalProfileLegalQuery c5440a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f232523e = interfaceC0087n;
            this.f232524f = c5440a;
            this.f232525g = enumC81214a;
            this.f232526h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f232523e, this.f232524f, this.f232525g, this.f232526h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f232522d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f232523e.mo241L2(this.f232524f, this.f232525g, this.f232526h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015d  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m182729j(@org.jetbrains.annotations.NotNull final md0.ContextInput r25, @org.jetbrains.annotations.NotNull final md0.UniversalProfileAdditionalTravelerContextInput r26, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r27, kotlin.InterfaceC88689q0 r28, wz2.EnumC81214a r29, uz2.EnumC76865f r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ow1.C58458j.m182729j(md0.u40, md0.hs4, md0.nt4, zv1.q0, wz2.a, uz2.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m182730k(InterfaceC0087n interfaceC0087n, UniversalProfileLegalQuery c5440a, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        interfaceC0087n.mo241L2(c5440a, enumC81214a, enumC76865f, true);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m182731l(ContextInput contextInput, UniversalProfileAdditionalTravelerContextInput universalProfileAdditionalTravelerContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, InterfaceC88689q0 interfaceC88689q0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m182729j(contextInput, universalProfileAdditionalTravelerContextInput, universalProfileClientInfoInput, interfaceC88689q0, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0189  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m182732m(final cv.UniversalProfileResponseLegal r23, final kotlin.InterfaceC88689q0 r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ow1.C58458j.m182732m(cv.a, zv1.q0, androidx.compose.ui.Modifier, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final void m182733n(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileLegalQuery.Data>> state, final InterfaceC88689q0 interfaceC88689q0, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174828475);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC88689q0) : interfaceC3048aMo12172C.mo12203Q(interfaceC88689q0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-174828475, i15, -1, "com.eg.shareduicomponents.customerprofile.legal.LegalInfo (Legal.kt:105)");
            }
            AbstractC76863d<UniversalProfileLegalQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1161439692);
                UniversalProfileResponseLegal universalProfileResponseLegalM25166a = ((UniversalProfileLegalQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerCompanionInformation().getUniversalProfileResponseLegal();
                if (universalProfileResponseLegalM25166a != null) {
                    interfaceC3048aMo12172C.mo12271u(1161594661);
                    UniversalProfileResponseLegal.Analytic analytic = (UniversalProfileResponseLegal.Analytic) CollectionsKt.firstOrNull(universalProfileResponseLegalM25166a.m60642a());
                    C88643b.m278528d(analytic != null ? analytic.getUniversalProfileImpressionAnalyticEvent() : null, tracking);
                    m182732m(universalProfileResponseLegalM25166a, interfaceC88689q0, null, tracking, interfaceC3048aMo12172C, (i15 & 112) | ((i15 << 3) & 7168), 4);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1161927570);
                    int i16 = i15 >> 3;
                    C88693r1.m278635g("User Account Legal", tracking, retry, interfaceC3048aMo12172C, (i16 & 896) | (i16 & 112) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(1162156722);
                    C88673l.m278597b(null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(1700032638);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1162242034);
                    interfaceC3048aMo12172C.mo12271u(1700059930);
                    if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                        interfaceC3048aMo12172C.mo12271u(1700062320);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O == companion.m12453a()) {
                            objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                        interfaceC3048aMo12172C.mo12262r();
                        if (m182738s(interfaceC53449i1)) {
                            interfaceC3048aMo12172C.mo12271u(1700071749);
                            boolean z14 = (i15 & 7168) == 2048;
                            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                            if (z14 || objMo12199O2 == companion.m12453a()) {
                                objMo12199O2 = new Function0() { // from class: ow1.c
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C58458j.m182740u(retry, interfaceC53449i1);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                            }
                            Function0 function0 = (Function0) objMo12199O2;
                            interfaceC3048aMo12172C.mo12262r();
                            interfaceC3048aMo12172C.mo12271u(1700067841);
                            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                            if (objMo12199O3 == companion.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: ow1.d
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C58458j.m182734o(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            C90465s0.m278640b(function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48);
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    int i17 = i15 >> 3;
                    C88693r1.m278635g("User Account Legal", tracking, retry, interfaceC3048aMo12172C, (i17 & 896) | (i17 & 112) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ow1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58458j.m182735p(state, interfaceC88689q0, tracking, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m182734o(InterfaceC53449i1 interfaceC53449i1) {
        m182739t(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m182735p(InterfaceC53426d3 interfaceC53426d3, InterfaceC88689q0 interfaceC88689q0, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m182733n(interfaceC53426d3, interfaceC88689q0, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m182736q(InterfaceC88689q0 interfaceC88689q0) {
        if (interfaceC88689q0 != null) {
            interfaceC88689q0.handle(InterfaceC88686p0.a.f366859a);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m182737r(UniversalProfileResponseLegal universalProfileResponseLegal, InterfaceC88689q0 interfaceC88689q0, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m182732m(universalProfileResponseLegal, interfaceC88689q0, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final boolean m182738s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m182739t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final Unit m182740u(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m182739t(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m182741v(@NotNull final UniversalProfileLegalContent.Link item, final int i14, @NotNull final Modifier modifier, final InterfaceC88689q0 interfaceC88689q0, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        List<UniversalProfileRedirectAction.Analytic> listM231911a;
        UniversalProfileRedirectAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1476152270);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= (i15 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC88689q0) : interfaceC3048aMo12172C.mo12203Q(interfaceC88689q0) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1476152270, i16, -1, "com.eg.shareduicomponents.customerprofile.legal.LegalLink (Legal.kt:216)");
            }
            UniversalProfileStandardLink universalProfileStandardLink = item.getUniversalProfileStandardLink();
            boolean z14 = true;
            AbstractC72106j.c cVar = new AbstractC72106j.c(universalProfileStandardLink.getText(), EnumC72105i.f289077h, false, !universalProfileStandardLink.getDisabled(), 0.0f, 0, universalProfileStandardLink.getText(), 52, null);
            UniversalProfileRedirectAction universalProfileRedirectAction = universalProfileStandardLink.getAction().getUniversalProfileRedirectAction();
            final UniversalProfileAnalyticEvent universalProfileAnalyticEvent = null;
            final String link = universalProfileRedirectAction != null ? universalProfileRedirectAction.getLink() : null;
            if (universalProfileRedirectAction != null && (listM231911a = universalProfileRedirectAction.m231911a()) != null && (analytic = (UniversalProfileRedirectAction.Analytic) CollectionsKt.firstOrNull(listM231911a)) != null) {
                universalProfileAnalyticEvent = analytic.getUniversalProfileAnalyticEvent();
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "LEGAL_LINK_ITEM_" + i14);
            interfaceC3048aMo12172C.mo12271u(1781678255);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(link) | interfaceC3048aMo12172C.mo12268t(universalProfileAnalyticEvent) | interfaceC3048aMo12172C.mo12203Q(tracking);
            if ((i16 & 7168) != 2048 && ((i16 & 4096) == 0 || !interfaceC3048aMo12172C.mo12203Q(interfaceC88689q0))) {
                z14 = false;
            }
            boolean z15 = zMo12268t | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ow1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58458j.m182742w(link, universalProfileAnalyticEvent, tracking, interfaceC88689q0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ow1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58458j.m182743x(item, i14, modifier, interfaceC88689q0, tracking, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m182742w(String str, UniversalProfileAnalyticEvent universalProfileAnalyticEvent, InterfaceC74590v interfaceC74590v, InterfaceC88689q0 interfaceC88689q0) {
        if (str != null) {
            C88643b.m278525a(universalProfileAnalyticEvent, interfaceC74590v);
            if (interfaceC88689q0 != null) {
                interfaceC88689q0.handle(new InterfaceC88686p0.Redirect(str, null, 2, null));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m182743x(UniversalProfileLegalContent.Link link, int i14, Modifier modifier, InterfaceC88689q0 interfaceC88689q0, InterfaceC74590v interfaceC74590v, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m182741v(link, i14, modifier, interfaceC88689q0, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
