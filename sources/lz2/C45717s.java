package lz2;

import android.content.res.Configuration;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import ch1.ComponentState;
import ch1.InterfaceC8198c;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.Error;
import nz2.C56438d;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import tj0.ComponentContentStart;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.ComponentStart;
import tj0.InterfaceC72640c0;
import uz2.AbstractC76863d;

/* compiled from: RumComponentWrapper.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a_\u0010\u000e\u001a\u00020\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aY\u0010\u0010\u001a\u00020\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0013\u001a\u00020\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aA\u0010\u0017\u001a\u00020\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001c\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"", "T", "Landroidx/compose/ui/Modifier;", "modifier", "Lbk0/d;", "viewMetadata", "", "componentId", "Ln0/d3;", "Luz2/d;", "state", "Lkotlin/Function1;", "", "content", "l", "(Landroidx/compose/ui/Modifier;Lbk0/d;Ljava/lang/String;Ln0/d3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "m", "(Landroidx/compose/ui/Modifier;Lbk0/d;Ljava/lang/String;Luz2/d;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lch1/a;", "k", "(Landroidx/compose/ui/Modifier;Lbk0/d;Ljava/lang/String;Lch1/a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Ltj0/c0;", "performanceProvider", "y", "(Lch1/a;Ltj0/c0;Lbk0/d;Ljava/lang/String;)V", "Ln0/i1;", "", "isContentStarted", "x", "(Ln0/i1;Ltj0/c0;Lbk0/d;Ljava/lang/String;)V", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lz2.s */
/* loaded from: classes2.dex */
public final class C45717s {
    /* JADX WARN: Removed duplicated region for block: B:100:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b5  */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m144000k(androidx.compose.p019ui.Modifier r24, bk0.ViewMetadata r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, @org.jetbrains.annotations.NotNull final ch1.ComponentState<T> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lz2.C45717s.m144000k(androidx.compose.ui.Modifier, bk0.d, java.lang.String, ch1.a, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0136  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m144001l(androidx.compose.p019ui.Modifier r13, bk0.ViewMetadata r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<? extends T>> r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lz2.C45717s.m144001l(androidx.compose.ui.Modifier, bk0.d, java.lang.String, n0.d3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0130  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m144002m(androidx.compose.p019ui.Modifier r13, bk0.ViewMetadata r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<? extends T> r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lz2.C45717s.m144002m(androidx.compose.ui.Modifier, bk0.d, java.lang.String, uz2.d, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final ComponentState m144003n(InterfaceC53426d3 interfaceC53426d3) {
        return C56438d.m175776c((AbstractC76863d) interfaceC53426d3.getValue());
    }

    /* renamed from: o */
    public static final InterfaceC53449i1 m144004o(InterfaceC72640c0 interfaceC72640c0, ViewMetadata viewMetadata, String str) {
        String viewID;
        if (viewMetadata == null || (viewID = viewMetadata.getViewID()) == null) {
            viewID = "";
        }
        interfaceC72640c0.trackEvent(new ComponentStart(viewID, str, null, 4, null));
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: p */
    public static final Unit m144005p(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Configuration configuration, InterfaceC42755d interfaceC42755d, InterfaceC72640c0 interfaceC72640c0, ViewMetadata viewMetadata, String str, InterfaceC3348w coordinates) {
        String viewID;
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue() && ((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            int iM143981h = C45704f.m143981h(configuration, interfaceC42755d, coordinates);
            if (viewMetadata == null || (viewID = viewMetadata.getViewID()) == null) {
                viewID = "";
            }
            interfaceC72640c0.trackEvent(new ComponentReadyForInteraction(viewID, str, iM143981h, null, 8, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m144006q(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m144007r(Modifier modifier, ViewMetadata viewMetadata, String str, ComponentState componentState, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144000k(modifier, viewMetadata, str, componentState, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m144008s(Modifier modifier, ViewMetadata viewMetadata, String str, InterfaceC53426d3 interfaceC53426d3, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144001l(modifier, viewMetadata, str, interfaceC53426d3, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final ComponentState m144009t(AbstractC76863d abstractC76863d) {
        return C56438d.m175776c(abstractC76863d);
    }

    /* renamed from: u */
    public static final Unit m144010u(Modifier modifier, ViewMetadata viewMetadata, String str, AbstractC76863d abstractC76863d, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144002m(modifier, viewMetadata, str, abstractC76863d, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final InterfaceC53449i1 m144011v() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: w */
    public static final InterfaceC53449i1 m144012w() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: x */
    public static final void m144013x(@NotNull InterfaceC53449i1<Boolean> isContentStarted, @NotNull InterfaceC72640c0 performanceProvider, ViewMetadata viewMetadata, @NotNull String componentId) {
        String viewID;
        Intrinsics.checkNotNullParameter(isContentStarted, "isContentStarted");
        Intrinsics.checkNotNullParameter(performanceProvider, "performanceProvider");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (isContentStarted.getValue().booleanValue()) {
            return;
        }
        isContentStarted.setValue(Boolean.TRUE);
        if (viewMetadata == null || (viewID = viewMetadata.getViewID()) == null) {
            viewID = "";
        }
        performanceProvider.trackEvent(new ComponentContentStart(viewID, componentId, null, 4, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable] */
    /* renamed from: y */
    public static final <T> void m144014y(@NotNull ComponentState<T> state, @NotNull InterfaceC72640c0 performanceProvider, ViewMetadata viewMetadata, @NotNull String componentId) {
        String viewID;
        Error error;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(performanceProvider, "performanceProvider");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        String message = null;
        if (state.m33555a() instanceof InterfaceC8198c) {
            T tM33555a = state.m33555a();
            Intrinsics.m123813h(tM33555a, "null cannot be cast to non-null type com.eg.sharedui.integral.QueryResponse<*>");
            ?? exception = ((InterfaceC8198c) tM33555a).getException();
            String exc = exception;
            if (exception == 0) {
                T tM33555a2 = state.m33555a();
                Intrinsics.m123813h(tM33555a2, "null cannot be cast to non-null type com.eg.sharedui.integral.QueryResponse<*>");
                List<Error> listMo33558b = ((InterfaceC8198c) tM33555a2).mo33558b();
                if (listMo33558b != null && (error = (Error) CollectionsKt.firstOrNull(listMo33558b)) != null) {
                    message = error.getMessage();
                }
                exc = new Exception(message);
            }
            message = exc;
        }
        ?? r64 = message;
        if (viewMetadata == null || (viewID = viewMetadata.getViewID()) == null) {
            viewID = "";
        }
        performanceProvider.trackEvent(new ComponentFailed(viewID, componentId, 0, r64, null, 20, null));
    }
}
