package com.p063eg.clickstream.debugger;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2797q1;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2808s;
import androidx.compose.material.C2813t;
import androidx.compose.material.C2822u3;
import androidx.compose.material.C2837x3;
import androidx.compose.material.C2840y1;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.material.InterfaceC2817t3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.p019ui.window.AndroidPopup_androidKt;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.C19435m;
import com.google.gson.JsonIOException;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.List;
import java.util.Locale;
import kotlin.AbstractC53500u1;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.C90423g0;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41069l;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p166d2.TextFieldValue;
import p197e2.LocaleList;
import p225f0.C26150a;
import p226f1.AbstractC26245g;
import p256g0.C28662a;
import p256g0.C28663b;
import p307i2.C33510a;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42759h;
import p396l2.C42766o;
import p396l2.C42774w;
import p607t1.C71326e;
import p658v0.C76975c;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;
import xv3.InterfaceC84103o0;

/* compiled from: EventDebuggerSheet.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001aM\u0010\b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\b\u0010\u0011\u001al\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00030\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a#\u0010%\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b%\u0010&\u001aJ\u0010*\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00030\u0017H\u0007¢\u0006\u0004\b*\u0010+\u001a:\u0010,\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000b2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00030\u0017H\u0007¢\u0006\u0004\b,\u0010-\u001a\u000f\u0010.\u001a\u00020\u0003H\u0007¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u0002002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0007¢\u0006\u0004\b2\u00103\u001aJ\u00108\u001a\u00020\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001e042\b\b\u0002\u00106\u001a\u00020\u001e2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u0017H\u0007¢\u0006\u0004\b8\u00109\u001a`\u0010<\u001a\u00020\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001e042\b\b\u0002\u00106\u001a\u00020\u001e2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010:\u001a\u00020\u00002\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b<\u0010=\u001a\u000f\u0010>\u001a\u00020\u0003H\u0007¢\u0006\u0004\b>\u0010/\u001a\u000f\u0010?\u001a\u00020\u0003H\u0007¢\u0006\u0004\b?\u0010/\u001a\u000f\u0010@\u001a\u00020\u0003H\u0007¢\u0006\u0004\b@\u0010/\u001a\u000f\u0010A\u001a\u00020\u0003H\u0007¢\u0006\u0004\bA\u0010/\u001a\u000f\u0010B\u001a\u00020\u0003H\u0007¢\u0006\u0004\bB\u0010/\u001a\u000f\u0010C\u001a\u00020\u0003H\u0007¢\u0006\u0004\bC\u0010/\u001a\u000f\u0010D\u001a\u00020\u0003H\u0007¢\u0006\u0004\bD\u0010/\"\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020K0E8\u0006¢\u0006\f\n\u0004\bL\u0010H\u001a\u0004\bM\u0010J¨\u0006P²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002²\u0006\u0010\u0010N\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010O\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "showDialog", "Lkotlin/Function0;", "", "onHideDialog", "EventDebuggerSheet", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "onBackPressed", "EventDebuggerScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "Lcom/eg/clickstream/debugger/ValidatedEvent;", Key.EVENTS, "", "eventCountMax", "backHandlerEnabled", "onClearEvents", "(Ljava/util/List;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Ln0/i1;", "Ld2/q0;", "searchState", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "event", "onEventClick", "EventList", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/util/List;ILn0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/eg/clickstream/debugger/Filter;", "filter", "", "searchFilter", "filterEvents", "(Ljava/util/List;Lcom/eg/clickstream/debugger/Filter;Ljava/lang/String;)Ljava/util/List;", "eventName", "filterByEventName", "(Ljava/lang/String;Ljava/lang/String;)Z", "onClose", "eventJson", "onCopy", "EventDetails", "(Lcom/eg/clickstream/debugger/ValidatedEvent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "EventCard", "(Lcom/eg/clickstream/debugger/ValidatedEvent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "EmptyView", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "SearchView", "(Landroidx/compose/ui/Modifier;Ln0/i1;Landroidx/compose/runtime/a;II)V", "", "filters", "selectedFilter", "onFilterSelect", "FilterView", "([Lcom/eg/clickstream/debugger/Filter;Lcom/eg/clickstream/debugger/Filter;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "show", "dismiss", "PopupMenu", "([Lcom/eg/clickstream/debugger/Filter;Lcom/eg/clickstream/debugger/Filter;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "EventDetailsPreview", "EventDebuggerScreenPreview", "CardPreview", "EmptyViewPreview", "SearchViewPreview", "FilterViewPreview", "PopMenuPreview", "Ln0/u1;", "Lcom/eg/clickstream/debugger/EventValidator;", "LocalEventValidator", "Ln0/u1;", "getLocalEventValidator", "()Ln0/u1;", "Lcom/google/gson/e;", "LocalGsonBuilder", "getLocalGsonBuilder", "selectedEvent", "showFilters", "clickstream-debugger_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes13.dex */
public final class EventDebuggerSheetKt {

    @NotNull
    private static final AbstractC53500u1<EventValidator> LocalEventValidator = C53482q.m167588d(null, new Function0<EventValidator>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$LocalEventValidator$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final EventValidator invoke() {
            throw new IllegalStateException("No EventValidator provider available");
        }
    }, 1, null);

    @NotNull
    private static final AbstractC53500u1<C19427e> LocalGsonBuilder = C53482q.m167588d(null, new Function0<C19427e>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$LocalGsonBuilder$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C19427e invoke() {
            C19427e c19427eM53935c = new C19428f().m53941i().m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
            return c19427eM53935c;
        }
    }, 1, null);

    /* compiled from: EventDebuggerSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerSheet$1", m123675f = "EventDebuggerSheet.kt", m123676l = {SuggestionResultType.FLIGHT, 98}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerSheet$1 */
    public static final class C89951 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ C2738f2 $sheetState;
        final /* synthetic */ boolean $showDialog;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C89951(boolean z14, C2738f2 c2738f2, Continuation<? super C89951> continuation) {
            super(2, continuation);
            this.$showDialog = z14;
            this.$sheetState = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C89951(this.$showDialog, this.$sheetState, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        
            if (r5.m10814n(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        
            if (r5.m10810j(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L38
            L1b:
                kotlin.ResultKt.m122984b(r5)
                boolean r5 = r4.$showDialog
                if (r5 == 0) goto L2d
                androidx.compose.material.f2 r5 = r4.$sheetState
                r4.label = r3
                java.lang.Object r4 = r5.m10814n(r4)
                if (r4 != r0) goto L38
                goto L37
            L2d:
                androidx.compose.material.f2 r5 = r4.$sheetState
                r4.label = r2
                java.lang.Object r4 = r5.m10810j(r4)
                if (r4 != r0) goto L38
            L37:
                return r0
            L38:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.debugger.EventDebuggerSheetKt.C89951.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C89951) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EventDebuggerSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerSheet$2", m123675f = "EventDebuggerSheet.kt", m123676l = {104}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerSheet$2 */
    public static final class C89962 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onHideDialog;
        final /* synthetic */ C2738f2 $sheetState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C89962(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super C89962> continuation) {
            super(2, continuation);
            this.$sheetState = c2738f2;
            this.$onHideDialog = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C89962(this.$sheetState, this.$onHideDialog, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final C2738f2 c2738f2 = this.$sheetState;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0<EnumC2743g2>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDebuggerSheet.2.1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final EnumC2743g2 invoke() {
                        return c2738f2.m10805e();
                    }
                });
                final Function0<Unit> function0 = this.$onHideDialog;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDebuggerSheet.2.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EnumC2743g2) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(@NotNull EnumC2743g2 enumC2743g2, @NotNull Continuation<? super Unit> continuation) {
                        if (enumC2743g2 == EnumC2743g2.Hidden) {
                            function0.invoke();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM167632s.collect(interfaceC5606j, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C89962) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EventDebuggerSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Filter.values().length];
            try {
                iArr[Filter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Filter.PASSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Filter.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Filter.EXPOSURES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void CardPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1221716236);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1221716236, i14, -1, "com.eg.clickstream.debugger.CardPreview (EventDebuggerSheet.kt:668)");
            }
            EventCard(new ValidatedEvent(new C19435m(), new EventValidationResult("Error message", false, C41062e.m123518e(new EventValidationIssue("Error message", "error", Key.EVENT_NAME, "event_nme"))), null, 4, null), new Function1<ValidatedEvent, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.CardPreview.1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ValidatedEvent it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ValidatedEvent validatedEvent) {
                    invoke2(validatedEvent);
                    return Unit.f159932a;
                }
            }, interfaceC3048aMo12172C, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.CardPreview.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EventDebuggerSheetKt.CardPreview(interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void EmptyView(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1363662034);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1363662034, i14, -1, "com.eg.clickstream.debugger.EmptyView (EventDebuggerSheet.kt:421)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f14 = 16;
            Modifier modifierM7348k = C1998d1.m7348k(companion, C42759h.m134762p(f14));
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b("No events found", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, 0L, FontWeight.INSTANCE.m31075a(), (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777211, (DefaultConstructorMarker) null), interfaceC3048a2, 6, 1572864, 65534);
            C2711a4.m10603b("Steps for getting events to show up\n", C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(f14), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, 54, 0, 131068);
            C2711a4.m10603b("1. Call Clickstream.enableDebugging(true) before publishing any event.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, 6, 0, 131070);
            C2711a4.m10603b("2. Trigger some clickstream events and come back to this screen.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, 6, 0, 131070);
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EmptyView.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                invoke(interfaceC3048a3, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a3, int i15) {
                EventDebuggerSheetKt.EmptyView(interfaceC3048a3, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void EmptyViewPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-631825678);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-631825678, i14, -1, "com.eg.clickstream.debugger.EmptyViewPreview (EventDebuggerSheet.kt:690)");
            }
            EmptyView(interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EmptyViewPreview.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EventDebuggerSheetKt.EmptyViewPreview(interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void EventCard(@NotNull final ValidatedEvent event, @NotNull final Function1<? super ValidatedEvent, Unit> onEventClick, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onEventClick, "onEventClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1481807731);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1481807731, i14, -1, "com.eg.clickstream.debugger.EventCard (EventDebuggerSheet.kt:345)");
        }
        C2813t.m11183a(C2258n.m8471d(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C42759h.m134762p(8), 0.0f, 0.0f, 13, null), false, null, null, new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventCard.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                onEventClick.invoke(event);
            }
        }, 7, null), null, 0L, 0L, null, 0.0f, C76975c.m241305b(interfaceC3048aMo12172C, 1606854896, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventCard.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                Modifier.Companion companion;
                String errorMessage;
                if ((i15 & 11) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1606854896, i15, -1, "com.eg.clickstream.debugger.EventCard.<anonymous> (EventDebuggerSheet.kt:353)");
                }
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(companion2, 0.0f, 1, null), C42759h.m134762p(16));
                ValidatedEvent validatedEvent = event;
                interfaceC3048a2.mo12197N(693286680);
                C2008g c2008g = C2008g.f10113a;
                C2008g.e eVarM7426g = c2008g.m7426g();
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(-1323940314);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7348k);
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a2)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(2058660585);
                C2038p1 c2038p1 = C2038p1.f10238a;
                Color.Companion companion5 = Color.INSTANCE;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C1882e.m6778d(companion2, companion5.m13139i(), null, 2, null), 1.0f, false, 2, null);
                interfaceC3048a2.mo12197N(-483455358);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(-1323940314);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM7538e);
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a2)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12197N(2058660585);
                C2044s c2044s = C2044s.f10280a;
                C2711a4.m10603b("Event Name: " + validatedEvent.getEventName() + "\nEvent Version: " + validatedEvent.getEventVersion() + "\nEvent Type: " + validatedEvent.getEventType() + "\nEvent Category: " + validatedEvent.getEventCategory() + "\n", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(16), (FontWeight) null, (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777213, (DefaultConstructorMarker) null), interfaceC3048a2, 0, 1572864, 65534);
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                String error = validatedEvent.getError();
                interfaceC3048a3.mo12197N(-1735325330);
                if (error != null) {
                    C2711a4.m10603b("Couldn't validate", C1998d1.m7352o(companion2, 0.0f, C42759h.m134762p(8), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(14), FontWeight.INSTANCE.m31075a(), (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777209, (DefaultConstructorMarker) null), interfaceC3048a2, 54, 0, 65532);
                    C2711a4.m10603b(error, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(14), (FontWeight) null, (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777213, (DefaultConstructorMarker) null), interfaceC3048a2, 0, 1572864, 65534);
                    interfaceC3048a3 = interfaceC3048a2;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a3.mo12221Z();
                interfaceC3048a3.mo12197N(-1830258429);
                EventValidationResult response = validatedEvent.getResponse();
                if (response == null || response.getEventValid()) {
                    companion = companion2;
                } else {
                    companion = companion2;
                    C2711a4.m10603b("Error Message", C1998d1.m7352o(companion2, 0.0f, C42759h.m134762p(8), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(14), FontWeight.INSTANCE.m31075a(), (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777209, (DefaultConstructorMarker) null), interfaceC3048a2, 54, 0, 65532);
                    EventValidationResult response2 = validatedEvent.getResponse();
                    if (response2 == null || (errorMessage = response2.getErrorMessage()) == null) {
                        errorMessage = "No error message was given";
                    }
                    C2711a4.m10603b(errorMessage, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(14), (FontWeight) null, (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777213, (DefaultConstructorMarker) null), interfaceC3048a2, 0, 1572864, 65534);
                    interfaceC3048a3 = interfaceC3048a2;
                }
                interfaceC3048a3.mo12221Z();
                interfaceC3048a3.mo12221Z();
                interfaceC3048a3.mo12244l();
                interfaceC3048a3.mo12221Z();
                interfaceC3048a3.mo12221Z();
                Modifier modifierMo7513c = c2038p1.mo7513c(companion, companion3.m12806i());
                interfaceC3048a3.mo12197N(733328855);
                InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(companion3.m12812o(), false, interfaceC3048a3, 0);
                interfaceC3048a3.mo12197N(-1323940314);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a3, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a3.mo12239i();
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d3 = C3297c0.m13981d(modifierMo7513c);
                if (interfaceC3048a3.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a3.mo12250n();
                if (interfaceC3048a3.getInserting()) {
                    interfaceC3048a3.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a3.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a3);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7209j, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                function3M13981d3.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a3)), interfaceC3048a3, 0);
                interfaceC3048a3.mo12197N(2058660585);
                C2024l c2024l = C2024l.f10204a;
                EventValidationResult response3 = validatedEvent.getResponse();
                Boolean boolValueOf = response3 != null ? Boolean.valueOf(response3.getEventValid()) : null;
                if (Intrinsics.m123810e(boolValueOf, Boolean.TRUE)) {
                    interfaceC3048a3.mo12197N(-1735324161);
                    C2801r1.m11140b(C28662a.m85406a(C26150a.f94770a.m77505a()), "Valid", null, ColorKt.Color(4280534354L), interfaceC3048a3, 3120, 4);
                    interfaceC3048a3.mo12221Z();
                } else if (Intrinsics.m123810e(boolValueOf, Boolean.FALSE)) {
                    interfaceC3048a3.mo12197N(-1735323955);
                    C2801r1.m11140b(C28663b.m85407a(C26150a.f94770a.m77505a()), "Invalid", null, companion5.m13136f(), interfaceC3048a3, 3120, 4);
                    interfaceC3048a3.mo12221Z();
                } else {
                    interfaceC3048a3.mo12197N(-1735323756);
                    C2801r1.m11139a(C71326e.m223049c(C9015R.drawable.ic_question_mark_24, interfaceC3048a3, 0), "Not validated", null, ColorKt.Color(4280534354L), interfaceC3048a3, 3128, 4);
                    interfaceC3048a2.mo12221Z();
                }
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12221Z();
                interfaceC3048a2.mo12221Z();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), interfaceC3048aMo12172C, 1572864, 62);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventCard.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EventDebuggerSheetKt.EventCard(event, onEventClick, interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EventDebuggerScreen(final kotlin.jvm.functions.Function0<kotlin.Unit> r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) throws com.google.gson.JsonIOException {
        /*
            r0 = 2104694615(0x7d731757, float:2.0195224E37)
            androidx.compose.runtime.a r6 = r12.mo12172C(r0)
            r12 = r14 & 1
            r1 = 2
            if (r12 == 0) goto L10
            r2 = r13 | 6
        Le:
            r9 = r2
            goto L20
        L10:
            r2 = r13 & 14
            if (r2 != 0) goto L1f
            boolean r2 = r6.mo12203Q(r11)
            if (r2 == 0) goto L1c
            r2 = 4
            goto L1d
        L1c:
            r2 = r1
        L1d:
            r2 = r2 | r13
            goto Le
        L1f:
            r9 = r13
        L20:
            r2 = r9 & 11
            if (r2 != r1) goto L30
            boolean r1 = r6.mo12229d()
            if (r1 != 0) goto L2b
            goto L30
        L2b:
            r6.mo12256p()
            goto Lc1
        L30:
            r10 = 0
            if (r12 == 0) goto L34
            r11 = r10
        L34:
            boolean r12 = androidx.compose.runtime.C3049b.m12463J()
            if (r12 == 0) goto L40
            r12 = -1
            java.lang.String r1 = "com.eg.clickstream.debugger.EventDebuggerScreen (EventDebuggerSheet.kt:123)"
            androidx.compose.runtime.C3049b.m12472S(r0, r9, r12, r1)
        L40:
            n0.u1<com.eg.clickstream.debugger.EventValidator> r12 = com.p063eg.clickstream.debugger.EventDebuggerSheetKt.LocalEventValidator
            java.lang.Object r12 = r6.mo12231e(r12)
            com.eg.clickstream.debugger.EventValidator r12 = (com.p063eg.clickstream.debugger.EventValidator) r12
            com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$viewModel$1 r0 = new com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$viewModel$1
            r0.<init>()
            r12 = 419377738(0x18ff324a, float:6.5966734E-24)
            r6.mo12197N(r12)
            x4.a r12 = p727x4.C81550a.f337110a
            r1 = 6
            androidx.lifecycle.i1 r2 = r12.m258235a(r6, r1)
            if (r2 == 0) goto Ld1
            w4.c r12 = new w4.c
            r12.<init>()
            java.lang.Class<com.eg.clickstream.debugger.EventDebuggerViewModel> r1 = com.p063eg.clickstream.debugger.EventDebuggerViewModel.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.m123839c(r1)
            r12.m247559a(r1, r0)
            androidx.lifecycle.g1$c r4 = r12.m247560b()
            boolean r12 = r2 instanceof androidx.view.InterfaceC4121o
            if (r12 == 0) goto L7b
            r12 = r2
            androidx.lifecycle.o r12 = (androidx.view.InterfaceC4121o) r12
            w4.a r12 = r12.getDefaultViewModelCreationExtras()
        L79:
            r5 = r12
            goto L7e
        L7b:
            w4.a$a r12 = p692w4.AbstractC78835a.a.f323498b
            goto L79
        L7e:
            r7 = 36936(0x9048, float:5.1758E-41)
            r8 = 0
            java.lang.Class<com.eg.clickstream.debugger.EventDebuggerViewModel> r1 = com.p063eg.clickstream.debugger.EventDebuggerViewModel.class
            r3 = 0
            androidx.lifecycle.d1 r12 = p727x4.C81552c.m258241d(r1, r2, r3, r4, r5, r6, r7, r8)
            r6.mo12221Z()
            com.eg.clickstream.debugger.EventDebuggerViewModel r12 = (com.p063eg.clickstream.debugger.EventDebuggerViewModel) r12
            aw3.s0 r0 = r12.getEvents()
            r1 = 8
            r2 = 1
            n0.d3 r0 = kotlin.C53493s2.m167615b(r0, r10, r6, r1, r2)
            java.util.List r0 = EventDebuggerScreen$lambda$0(r0)
            r3 = r2
            int r2 = r12.getEventCountMax()
            if (r11 == 0) goto La5
            goto La6
        La5:
            r3 = 0
        La6:
            com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$1 r5 = new com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$1
            r5.<init>()
            int r12 = r9 << 9
            r12 = r12 & 7168(0x1c00, float:1.0045E-41)
            r7 = r12 | 8
            r8 = 0
            r4 = r11
            r1 = r0
            EventDebuggerScreen(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r11 = androidx.compose.runtime.C3049b.m12463J()
            if (r11 == 0) goto Lc0
            androidx.compose.runtime.C3049b.m12471R()
        Lc0:
            r11 = r4
        Lc1:
            n0.i2 r12 = r6.mo12181F()
            if (r12 != 0) goto Lc8
            return
        Lc8:
            com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$2 r0 = new com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$2
            r0.<init>()
            r12.mo12535a(r0)
            return
        Ld1:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.debugger.EventDebuggerSheetKt.EventDebuggerScreen(kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    private static final List<ValidatedEvent> EventDebuggerScreen$lambda$0(InterfaceC53426d3<? extends List<ValidatedEvent>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ValidatedEvent EventDebuggerScreen$lambda$2(InterfaceC53449i1<ValidatedEvent> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    public static final void EventDebuggerScreenPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2058189049);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2058189049, i14, -1, "com.eg.clickstream.debugger.EventDebuggerScreenPreview (EventDebuggerSheet.kt:607)");
            }
            C2840y1.m11355a(null, null, null, ComposableSingletons$EventDebuggerSheetKt.INSTANCE.m279823getLambda10$clickstream_debugger_release(), interfaceC3048aMo12172C, 3072, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDebuggerScreenPreview.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EventDebuggerSheetKt.EventDebuggerScreenPreview(interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void EventDebuggerSheet(final boolean z14, @NotNull final Function0<Unit> onHideDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(onHideDialog, "onHideDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(162809388);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onHideDialog) ? 32 : 16;
        }
        final int i16 = i15;
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(162809388, i16, -1, "com.eg.clickstream.debugger.EventDebuggerSheet (EventDebuggerSheet.kt:87)");
            }
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, new Function1<EnumC2743g2, Boolean>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerSheet$sheetState$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull EnumC2743g2 it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(it != EnumC2743g2.HalfExpanded);
                }
            }, false, interfaceC3048aMo12172C, 390, 10);
            C90423g0.m167427g(Boolean.valueOf(z14), new C89951(z14, c2738f2M10779j, null), interfaceC3048aMo12172C, (i16 & 14) | 64);
            C89962 c89962 = new C89962(c2738f2M10779j, onHideDialog, null);
            int i17 = C2738f2.f14586e;
            C90423g0.m167427g(c2738f2M10779j, c89962, interfaceC3048aMo12172C, i17 | 64);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2733e2.m10771b(C76975c.m241305b(interfaceC3048aMo12172C, 860165310, true, new Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDebuggerSheet.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a3, Integer num) throws JsonIOException {
                    invoke(interfaceC2039q, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(@NotNull InterfaceC2039q ModalBottomSheetLayout, InterfaceC3048a interfaceC3048a3, int i18) throws JsonIOException {
                    Intrinsics.checkNotNullParameter(ModalBottomSheetLayout, "$this$ModalBottomSheetLayout");
                    if ((i18 & 81) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(860165310, i18, -1, "com.eg.clickstream.debugger.EventDebuggerSheet.<anonymous> (EventDebuggerSheet.kt:113)");
                    }
                    final Function0<Unit> function0 = onHideDialog;
                    interfaceC3048a3.mo12197N(1157296644);
                    boolean zMo12268t = interfaceC3048a3.mo12268t(function0);
                    Object objMo12199O = interfaceC3048a3.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerSheet$3$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function0.invoke();
                            }
                        };
                        interfaceC3048a3.mo12187I(objMo12199O);
                    }
                    interfaceC3048a3.mo12221Z();
                    if (!c2738f2M10779j.m10812l()) {
                        objMo12199O = null;
                    }
                    EventDebuggerSheetKt.EventDebuggerScreen((Function0) objMo12199O, interfaceC3048a3, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), c2738f2M10779j, false, null, 0.0f, 0L, 0L, 0L, ComposableSingletons$EventDebuggerSheetKt.INSTANCE.m279822getLambda1$clickstream_debugger_release(), interfaceC3048a2, (i17 << 6) | 805306422, 504);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDebuggerSheet.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                invoke(interfaceC3048a3, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a3, int i18) {
                EventDebuggerSheetKt.EventDebuggerSheet(z14, onHideDialog, interfaceC3048a3, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void EventDetails(final ValidatedEvent validatedEvent, @NotNull final Function0<Unit> onClose, @NotNull final Function1<? super String, Unit> onCopy, InterfaceC3048a interfaceC3048a, final int i14) throws JsonIOException {
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onCopy, "onCopy");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(627881637);
        if (C3049b.m12463J()) {
            C3049b.m12472S(627881637, i14, -1, "com.eg.clickstream.debugger.EventDetails (EventDebuggerSheet.kt:287)");
        }
        C19427e c19427e = (C19427e) interfaceC3048aMo12172C.mo12231e(LocalGsonBuilder);
        final String strM53916w = c19427e.m53916w(validatedEvent != null ? validatedEvent.getRequestPayload() : null);
        final String strM53917x = c19427e.m53917x(validatedEvent != null ? validatedEvent.getResponse() : null);
        Modifier.Companion companion = Modifier.INSTANCE;
        float f14 = 16;
        Modifier modifierM6778d = C1882e.m6778d(C1998d1.m7348k(C2043r1.m7569d(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 1, null), C42759h.m134762p(f14)), Color.INSTANCE.m13139i(), null, 2, null);
        interfaceC3048aMo12172C.mo12197N(-483455358);
        C2008g c2008g = C2008g.f10113a;
        C2008g.m mVarM7427h = c2008g.m7427h();
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM6778d);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        Modifier modifierM6667f = ScrollKt.m6667f(InterfaceC2039q.m7546b(c2044s, companion, 1.0f, false, 2, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM6667f);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        FontWeight.Companion companion4 = FontWeight.INSTANCE;
        C2711a4.m10603b("Response Payload", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(16), companion4.m31075a(), (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777209, (DefaultConstructorMarker) null), interfaceC3048aMo12172C, 6, 0, 65534);
        Intrinsics.m123812g(strM53917x);
        C2711a4.m10603b(strM53917x, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048aMo12172C, 0, 0, 131070);
        C2711a4.m10603b("Request Payload", C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(f14), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(0L, C42774w.m134876f(16), companion4.m31075a(), (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777209, (DefaultConstructorMarker) null), interfaceC3048aMo12172C, 54, 0, 65532);
        Intrinsics.m123812g(strM53916w);
        C2711a4.m10603b(strM53916w, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048aMo12172C, 0, 0, 131070);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        Modifier modifierMo7548c = c2044s.mo7548c(companion, companion2.m12807j());
        interfaceC3048aMo12172C.mo12197N(693286680);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
        Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d3 = C3297c0.m13981d(modifierMo7548c);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a3);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
        if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
            interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
            interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
        }
        function3M13981d3.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C42759h.m134762p(f14), 0.0f, 11, null);
        interfaceC3048aMo12172C.mo12197N(511388516);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(onCopy) | interfaceC3048aMo12172C.mo12268t(strM53916w);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDetails$1$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function1<String, Unit> function1 = onCopy;
                    String requestJson = strM53916w;
                    Intrinsics.checkNotNullExpressionValue(requestJson, "$requestJson");
                    function1.invoke(requestJson);
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        ComposableSingletons$EventDebuggerSheetKt composableSingletons$EventDebuggerSheetKt = ComposableSingletons$EventDebuggerSheetKt.INSTANCE;
        C2808s.m11167a((Function0) objMo12199O, modifierM7352o, false, null, null, null, null, null, null, composableSingletons$EventDebuggerSheetKt.m279826getLambda3$clickstream_debugger_release(), interfaceC3048aMo12172C, 805306416, 508);
        Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, 0.0f, C42759h.m134762p(f14), 0.0f, 11, null);
        interfaceC3048aMo12172C.mo12197N(511388516);
        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(onCopy) | interfaceC3048aMo12172C.mo12268t(strM53917x);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDetails$1$2$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function1<String, Unit> function1 = onCopy;
                    String responseJson = strM53917x;
                    Intrinsics.checkNotNullExpressionValue(responseJson, "$responseJson");
                    function1.invoke(responseJson);
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C2808s.m11167a((Function0) objMo12199O2, modifierM7352o2, false, null, null, null, null, null, null, composableSingletons$EventDebuggerSheetKt.m279827getLambda4$clickstream_debugger_release(), interfaceC3048aMo12172C, 805306416, 508);
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(onClose);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDetails$1$2$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    onClose.invoke();
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C2808s.m11167a((Function0) objMo12199O3, null, false, null, null, null, null, null, null, composableSingletons$EventDebuggerSheetKt.m279828getLambda5$clickstream_debugger_release(), interfaceC3048aMo12172C, 805306368, 510);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDetails.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws JsonIOException {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) throws JsonIOException {
                EventDebuggerSheetKt.EventDetails(validatedEvent, onClose, onCopy, interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void EventDetailsPreview(InterfaceC3048a interfaceC3048a, final int i14) throws JsonIOException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1000947268);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1000947268, i14, -1, "com.eg.clickstream.debugger.EventDetailsPreview (EventDebuggerSheet.kt:577)");
            }
            EventDetails(new ValidatedEvent(new C19435m(), new EventValidationResult("Error message", false, C41063f.m123530q(new EventValidationIssue("First issue", "error", Key.EVENT_NAME, "event_nme"), new EventValidationIssue("Second issue", "error", Key.EVENT_NAME, "event_nme"))), null, 4, null), new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDetailsPreview.1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }
            }, new Function1<String, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDetailsPreview.2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.f159932a;
                }
            }, interfaceC3048aMo12172C, 440);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDetailsPreview.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws JsonIOException {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) throws JsonIOException {
                EventDebuggerSheetKt.EventDetailsPreview(interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EventList(final LazyListState lazyListState, final List<ValidatedEvent> list, final int i14, final InterfaceC53449i1<TextFieldValue> interfaceC53449i1, final Function1<? super ValidatedEvent, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-308671502);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-308671502, i15, -1, "com.eg.clickstream.debugger.EventList (EventDebuggerSheet.kt:208)");
        }
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Filter.ALL, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
        Filter[] filterArrValues = Filter.values();
        final List listM123562W = C41069l.m123562W(filterEvents(list, EventList$lambda$11(interfaceC53449i12), interfaceC53449i1.getValue().m62133h()));
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM7348k = C1998d1.m7348k(companion2, C42759h.m134762p(16));
        interfaceC3048aMo12172C.mo12197N(-483455358);
        C2008g c2008g = C2008g.f10113a;
        C2008g.m mVarM7427h = c2008g.m7427h();
        InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7348k);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
        interfaceC3048aMo12172C.mo12197N(693286680);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM7573h);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        SearchView(InterfaceC2035o1.m7538e(C2038p1.f10238a, companion2, 1.0f, false, 2, null), interfaceC53449i1, interfaceC3048aMo12172C, (i15 >> 6) & 112, 0);
        Filter filterEventList$lambda$11 = EventList$lambda$11(interfaceC53449i12);
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1<Filter, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventList$1$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Filter filter) {
                    invoke2(filter);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Filter filter) {
                    Intrinsics.checkNotNullParameter(filter, "filter");
                    interfaceC53449i12.setValue(filter);
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        FilterView(filterArrValues, filterEventList$lambda$11, (Function1) objMo12199O2, interfaceC3048aMo12172C, 8, 0);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        float f14 = 8;
        C2080b.m7739a(InterfaceC2039q.m7546b(c2044s, C1998d1.m7352o(C1882e.m6778d(companion2, Color.INSTANCE.m13139i(), null, 2, null), 0.0f, C42759h.m134762p(f14), 0.0f, 0.0f, 13, null), 1.0f, false, 2, null), lazyListState, null, false, null, null, null, false, new Function1<InterfaceC2252x, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventList$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
                invoke2(interfaceC2252x);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
                Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                final List<ValidatedEvent> list2 = listM123562W;
                final int i16 = i14;
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1185109244, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventList$1$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC2082c, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(@NotNull InterfaceC2082c item, InterfaceC3048a interfaceC3048a2, int i17) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i17 & 81) == 16 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1185109244, i17, -1, "com.eg.clickstream.debugger.EventList.<anonymous>.<anonymous>.<anonymous> (EventDebuggerSheet.kt:239)");
                        }
                        C2711a4.m10603b("Showing last " + list2.size() + AgentHeaderCreator.AGENT_DIVIDER + i16 + " events only. Latest events on top.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, 0, 0, 131070);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }), 3, null);
                final List<ValidatedEvent> list3 = listM123562W;
                final Function1<ValidatedEvent, Unit> function12 = function1;
                final int i17 = i15;
                final C8980x347ffff1 c8980x347ffff1 = new Function1() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventList$1$2$invoke$$inlined$items$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(ValidatedEvent validatedEvent) {
                        return null;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke((ValidatedEvent) obj);
                    }
                };
                LazyColumn.mo7967j(list3.size(), null, new Function1<Integer, Object>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventList$1$2$invoke$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i18) {
                        return c8980x347ffff1.invoke(list3.get(i18));
                    }
                }, C76975c.m241306c(-632812321, true, new Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventList$1$2$invoke$$inlined$items$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a2, Integer num2) {
                        invoke(interfaceC2082c, num.intValue(), interfaceC3048a2, num2.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(@NotNull InterfaceC2082c items, int i18, InterfaceC3048a interfaceC3048a2, int i19) {
                        int i24;
                        Intrinsics.checkNotNullParameter(items, "$this$items");
                        if ((i19 & 14) == 0) {
                            i24 = (interfaceC3048a2.mo12268t(items) ? 4 : 2) | i19;
                        } else {
                            i24 = i19;
                        }
                        if ((i19 & 112) == 0) {
                            i24 |= interfaceC3048a2.mo12283y(i18) ? 32 : 16;
                        }
                        if ((i24 & 731) == 146 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-632812321, i24, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
                        }
                        EventDebuggerSheetKt.EventCard((ValidatedEvent) list3.get(i18), function12, interfaceC3048a2, ((i17 >> 9) & 112) | 8);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
        }, interfaceC3048aMo12172C, (i15 << 3) & 112, 252);
        Modifier modifierMo7548c = c2044s.mo7548c(C1998d1.m7352o(companion2, 0.0f, C42759h.m134762p(f14), 0.0f, 0.0f, 13, null), companion3.m12807j());
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(function0);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventList$1$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    function0.invoke();
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C2808s.m11167a((Function0) objMo12199O3, modifierMo7548c, false, null, null, null, null, null, null, ComposableSingletons$EventDebuggerSheetKt.INSTANCE.m279825getLambda2$clickstream_debugger_release(), interfaceC3048aMo12172C, 805306368, 508);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventList.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                EventDebuggerSheetKt.EventList(lazyListState, list, i14, interfaceC53449i1, function1, function0, interfaceC3048a2, C53512x1.m167679a(i15 | 1));
            }
        });
    }

    private static final Filter EventList$lambda$11(InterfaceC53449i1<Filter> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    public static final void FilterView(@NotNull final Filter[] filters, Filter filter, @NotNull final Function1<? super Filter, Unit> onFilterSelect, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(onFilterSelect, "onFilterSelect");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(664457827);
        final Filter filter2 = (i15 & 2) != 0 ? Filter.ALL : filter;
        if (C3049b.m12463J()) {
            C3049b.m12472S(664457827, i14, -1, "com.eg.clickstream.debugger.FilterView (EventDebuggerSheet.kt:498)");
        }
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$FilterView$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    EventDebuggerSheetKt.FilterView$lambda$29(interfaceC53449i1, !EventDebuggerSheetKt.FilterView$lambda$28(r1));
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C2797q1.m11118a((Function0) objMo12199O2, null, false, null, ComposableSingletons$EventDebuggerSheetKt.INSTANCE.m279832getLambda9$clickstream_debugger_release(), interfaceC3048aMo12172C, 24576, 14);
        boolean zFilterView$lambda$28 = FilterView$lambda$28(interfaceC53449i1);
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$FilterView$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    EventDebuggerSheetKt.FilterView$lambda$29(interfaceC53449i1, false);
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        PopupMenu(filters, filter2, onFilterSelect, zFilterView$lambda$28, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i14 & 112) | 8 | (i14 & 896), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.FilterView.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                EventDebuggerSheetKt.FilterView(filters, filter2, onFilterSelect, interfaceC3048a2, C53512x1.m167679a(i14 | 1), i15);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FilterView$lambda$28(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FilterView$lambda$29(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    public static final void FilterViewPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1017213767);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1017213767, i14, -1, "com.eg.clickstream.debugger.FilterViewPreview (EventDebuggerSheet.kt:703)");
            }
            FilterView(Filter.values(), null, new Function1<Filter, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.FilterViewPreview.1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Filter it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Filter filter) {
                    invoke2(filter);
                    return Unit.f159932a;
                }
            }, interfaceC3048aMo12172C, 392, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.FilterViewPreview.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EventDebuggerSheetKt.FilterViewPreview(interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void PopMenuPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-604238032);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-604238032, i14, -1, "com.eg.clickstream.debugger.PopMenuPreview (EventDebuggerSheet.kt:713)");
            }
            C2840y1.m11355a(null, null, null, ComposableSingletons$EventDebuggerSheetKt.INSTANCE.m279824getLambda11$clickstream_debugger_release(), interfaceC3048aMo12172C, 3072, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.PopMenuPreview.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EventDebuggerSheetKt.PopMenuPreview(interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    public static final void PopupMenu(@NotNull final Filter[] filters, Filter filter, @NotNull final Function1<? super Filter, Unit> onFilterSelect, final boolean z14, @NotNull final Function0<Unit> dismiss, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Filter filter2;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(onFilterSelect, "onFilterSelect");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1038193287);
        final Filter filter3 = (i15 & 2) != 0 ? Filter.ALL : filter;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(-1038193287, i16, -1, "com.eg.clickstream.debugger.PopupMenu (EventDebuggerSheet.kt:528)");
        } else {
            i16 = i14;
        }
        if (z14) {
            InterfaceC3070c interfaceC3070cM12811n = InterfaceC3070c.INSTANCE.m12811n();
            C3640n c3640n = new C3640n(true, false, false, null, false, false, 62, null);
            long jM134819a = C42766o.m134819a(0, 100);
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(dismiss);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$PopupMenu$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        dismiss.invoke();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Function0 function0 = (Function0) objMo12199O;
            final int i17 = i16;
            filter2 = filter3;
            AndroidPopup_androidKt.m15493c(interfaceC3070cM12811n, jM134819a, function0, c3640n, C76975c.m241305b(interfaceC3048aMo12172C, -481731551, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.PopupMenu.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    int i19;
                    int i24;
                    Filter filter4;
                    Modifier.Companion companion;
                    int i25;
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    int i26 = 0;
                    Integer num = 0;
                    if ((i18 & 11) == 2 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-481731551, i18, -1, "com.eg.clickstream.debugger.PopupMenu.<anonymous> (EventDebuggerSheet.kt:536)");
                    }
                    int i27 = 1;
                    Modifier modifierM12877b = C3091s.m12877b(C2042r0.m7556b(C1882e.m6778d(Modifier.INSTANCE, Color.INSTANCE.m13139i(), null, 2, null), EnumC2048t0.Min), C42759h.m134762p(1), null, false, 0L, 0L, 30, null);
                    Filter[] filterArr = filters;
                    final Function1<Filter, Unit> function1 = onFilterSelect;
                    final Function0<Unit> function02 = dismiss;
                    Filter filter5 = filter3;
                    interfaceC3048a3.mo12197N(-483455358);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a3, 0);
                    int i28 = -1323940314;
                    interfaceC3048a3.mo12197N(-1323940314);
                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM12877b);
                    if (interfaceC3048a3.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a3.mo12250n();
                    if (interfaceC3048a3.getInserting()) {
                        interfaceC3048a3.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a3.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a3)), interfaceC3048a3, num);
                    interfaceC3048a3.mo12197N(2058660585);
                    C2044s c2044s = C2044s.f10280a;
                    interfaceC3048a3.mo12197N(832772105);
                    int length = filterArr.length;
                    int i29 = 0;
                    while (i29 < length) {
                        final Filter filter6 = filterArr[i29];
                        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        interfaceC3048a3.mo12197N(1618982084);
                        boolean zMo12268t2 = interfaceC3048a3.mo12268t(function1) | interfaceC3048a3.mo12268t(filter6) | interfaceC3048a3.mo12268t(function02);
                        Object objMo12199O2 = interfaceC3048a3.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$PopupMenu$2$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function1.invoke(filter6);
                                    function02.invoke();
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a3.mo12221Z();
                        Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(C2258n.m8471d(companion3, false, null, null, (Function0) objMo12199O2, 7, null), C42759h.m134762p(16)), 0.0f, i27, null);
                        interfaceC3048a3.mo12197N(693286680);
                        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a3, 48);
                        interfaceC3048a3.mo12197N(i28);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048a3, i26);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a3.mo12239i();
                        InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierM7573h);
                        if (interfaceC3048a3.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a3.mo12250n();
                        if (interfaceC3048a3.getInserting()) {
                            interfaceC3048a3.mo12213V(function0M14357a2);
                        } else {
                            interfaceC3048a3.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a3);
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a3)), interfaceC3048a3, num);
                        interfaceC3048a3.mo12197N(2058660585);
                        C2038p1 c2038p1 = C2038p1.f10238a;
                        if (filter6 == filter5) {
                            interfaceC3048a3.mo12197N(182360775);
                            filter4 = filter6;
                            i24 = i29;
                            companion = companion3;
                            i19 = length;
                            i25 = 1;
                            C2801r1.m11140b(C28662a.m85406a(C26150a.f94770a.m77505a()), null, null, 0L, interfaceC3048a3, 48, 12);
                            interfaceC3048a3.mo12221Z();
                        } else {
                            i19 = length;
                            i24 = i29;
                            filter4 = filter6;
                            companion = companion3;
                            i25 = 1;
                            interfaceC3048a3.mo12197N(182360998);
                            C2049t1.m7612a(C2043r1.m7557A(companion, C42759h.m134762p(24)), interfaceC3048a3, 6);
                            interfaceC3048a3.mo12221Z();
                        }
                        C2711a4.m10603b(filter4.getTitle(), C1998d1.m7352o(companion, C42759h.m134762p(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, 48, 0, 131068);
                        interfaceC3048a2.mo12221Z();
                        interfaceC3048a2.mo12244l();
                        interfaceC3048a2.mo12221Z();
                        interfaceC3048a2.mo12221Z();
                        i29 = i24 + 1;
                        interfaceC3048a3 = interfaceC3048a2;
                        length = i19;
                        i27 = i25;
                        filter5 = filter5;
                        num = num;
                        filterArr = filterArr;
                        function1 = function1;
                        function02 = function02;
                        i28 = i28;
                        i26 = 0;
                    }
                    interfaceC3048a2.mo12221Z();
                    interfaceC3048a2.mo12221Z();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12221Z();
                    interfaceC3048a2.mo12221Z();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), interfaceC3048aMo12172C, 27702, 0);
        } else {
            filter2 = filter3;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        final Filter filter4 = filter2;
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.PopupMenu.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                EventDebuggerSheetKt.PopupMenu(filters, filter4, onFilterSelect, z14, dismiss, interfaceC3048a2, C53512x1.m167679a(i14 | 1), i15);
            }
        });
    }

    public static final void SearchView(Modifier modifier, @NotNull final InterfaceC53449i1<TextFieldValue> state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(496917697);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 14) == 0) {
            modifier2 = modifier;
            i16 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(496917697, i16, -1, "com.eg.clickstream.debugger.SearchView (EventDebuggerSheet.kt:437)");
            }
            TextFieldValue value = state.getValue();
            Modifier.Companion companion = Modifier.INSTANCE;
            float fM134762p = C42759h.m134762p(1);
            Color.Companion companion2 = Color.INSTANCE;
            Modifier modifierThen = BorderKt.m6646h(companion, fM134762p, companion2.m13134d(), null, 4, null).then(modifier3);
            TextStyle textStyle = new TextStyle(0L, C42774w.m134876f(18), (FontWeight) null, (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, (C33528s) null, 16777213, (DefaultConstructorMarker) null);
            InterfaceC3172f2 interfaceC3172f2M13574a = C3220s1.m13574a();
            Modifier modifier4 = modifier3;
            final int i18 = i16;
            InterfaceC2817t3 interfaceC2817t3M11227g = C2822u3.f15624a.m11227g(companion2.m13134d(), 0L, companion2.m13139i(), companion2.m13134d(), 0L, companion2.m13137g(), companion2.m13137g(), companion2.m13137g(), 0L, companion2.m13134d(), 0L, 0L, companion2.m13134d(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, interfaceC3048aMo12172C, 819662214, 384, 48, 2092306);
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(state);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1<TextFieldValue, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$SearchView$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                        invoke2(textFieldValue);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull TextFieldValue value2) {
                        Intrinsics.checkNotNullParameter(value2, "value");
                        state.setValue(value2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Function1 function1 = (Function1) objMo12199O;
            ComposableSingletons$EventDebuggerSheetKt composableSingletons$EventDebuggerSheetKt = ComposableSingletons$EventDebuggerSheetKt.INSTANCE;
            C2837x3.m11311a(value, function1, modifierThen, false, false, textStyle, null, composableSingletons$EventDebuggerSheetKt.m279829getLambda6$clickstream_debugger_release(), composableSingletons$EventDebuggerSheetKt.m279830getLambda7$clickstream_debugger_release(), C76975c.m241305b(interfaceC3048aMo12172C, 2015955944, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.SearchView.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a3, int i19) {
                    if ((i19 & 11) == 2 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(2015955944, i19, -1, "com.eg.clickstream.debugger.SearchView.<anonymous> (EventDebuggerSheet.kt:461)");
                    }
                    if (!Intrinsics.m123810e(state.getValue(), new TextFieldValue("", 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null))) {
                        final InterfaceC53449i1<TextFieldValue> interfaceC53449i1 = state;
                        interfaceC3048a3.mo12197N(1157296644);
                        boolean zMo12268t2 = interfaceC3048a3.mo12268t(interfaceC53449i1);
                        Object objMo12199O2 = interfaceC3048a3.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$SearchView$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f159932a;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    interfaceC53449i1.setValue(new TextFieldValue("", 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null));
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a3.mo12221Z();
                        C2797q1.m11118a((Function0) objMo12199O2, null, false, null, ComposableSingletons$EventDebuggerSheetKt.INSTANCE.m279831getLambda8$clickstream_debugger_release(), interfaceC3048a3, 24576, 14);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), false, null, null, null, true, 0, 0, null, interfaceC3172f2M13574a, interfaceC2817t3M11227g, interfaceC3048aMo12172C, 918749184, 100687872, 244824);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.SearchView.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                invoke(interfaceC3048a3, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a3, int i19) {
                EventDebuggerSheetKt.SearchView(modifier2, state, interfaceC3048a3, C53512x1.m167679a(i14 | 1), i15);
            }
        });
    }

    public static final void SearchViewPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-828317975);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-828317975, i14, -1, "com.eg.clickstream.debugger.SearchViewPreview (EventDebuggerSheet.kt:696)");
            }
            interfaceC3048aMo12172C.mo12197N(-492369756);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(new TextFieldValue("", 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            SearchView(null, (InterfaceC53449i1) objMo12199O, interfaceC3048aMo12172C, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.SearchViewPreview.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                EventDebuggerSheetKt.SearchViewPreview(interfaceC3048a2, C53512x1.m167679a(i14 | 1));
            }
        });
    }

    private static final boolean filterByEventName(String str, String str2) {
        if (str2 == null || StringsKt.m130339n0(str2)) {
            return true;
        }
        if (str != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase != null) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = str2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                return StringsKt.m130301U(lowerCase, lowerCase2, false, 2, null);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.util.List<com.p063eg.clickstream.debugger.ValidatedEvent> filterEvents(java.util.List<com.p063eg.clickstream.debugger.ValidatedEvent> r7, com.p063eg.clickstream.debugger.Filter r8, java.lang.String r9) {
        /*
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        Lb:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L59
            java.lang.Object r1 = r7.next()
            r2 = r1
            com.eg.clickstream.debugger.ValidatedEvent r2 = (com.p063eg.clickstream.debugger.ValidatedEvent) r2
            int[] r3 = com.eg.clickstream.debugger.EventDebuggerSheetKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r8.ordinal()
            r3 = r3[r4]
            r4 = 1
            if (r3 == r4) goto L53
            r5 = 2
            r6 = 0
            if (r3 == r5) goto L47
            r5 = 3
            if (r3 == r5) goto L38
            r4 = 4
            if (r3 != r4) goto L32
            boolean r4 = r2.isExposureEvent()
            goto L53
        L32:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L38:
            com.eg.clickstream.debugger.EventValidationResult r2 = r2.getResponse()
            if (r2 == 0) goto L45
            boolean r2 = r2.getEventValid()
            if (r2 != 0) goto L45
            goto L53
        L45:
            r4 = r6
            goto L53
        L47:
            com.eg.clickstream.debugger.EventValidationResult r2 = r2.getResponse()
            if (r2 == 0) goto L45
            boolean r2 = r2.getEventValid()
            if (r2 != r4) goto L45
        L53:
            if (r4 == 0) goto Lb
            r0.add(r1)
            goto Lb
        L59:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r0.iterator()
        L62:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r8.next()
            r1 = r0
            com.eg.clickstream.debugger.ValidatedEvent r1 = (com.p063eg.clickstream.debugger.ValidatedEvent) r1
            java.lang.String r1 = r1.getEventName()
            boolean r1 = filterByEventName(r1, r9)
            if (r1 == 0) goto L62
            r7.add(r0)
            goto L62
        L7d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.debugger.EventDebuggerSheetKt.filterEvents(java.util.List, com.eg.clickstream.debugger.Filter, java.lang.String):java.util.List");
    }

    public static /* synthetic */ List filterEvents$default(List list, Filter filter, String str, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = "";
        }
        return filterEvents(list, filter, str);
    }

    @NotNull
    public static final AbstractC53500u1<EventValidator> getLocalEventValidator() {
        return LocalEventValidator;
    }

    @NotNull
    public static final AbstractC53500u1<C19427e> getLocalGsonBuilder() {
        return LocalGsonBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EventDebuggerScreen(final List<ValidatedEvent> list, final int i14, final boolean z14, Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i15, final int i16) throws JsonIOException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-355331150);
        final Function0<Unit> function03 = (i16 & 8) != 0 ? null : function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-355331150, i15, -1, "com.eg.clickstream.debugger.EventDebuggerScreen (EventDebuggerSheet.kt:147)");
        }
        final InterfaceC3438a1 interfaceC3438a1 = (InterfaceC3438a1) interfaceC3048aMo12172C.mo12231e(C3448c1.m14925f());
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(new TextFieldValue("", 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null), null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
        int i17 = i15 >> 6;
        interfaceC3048aMo12172C.mo12197N(511388516);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12268t(function03);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (EventDebuggerSheetKt.EventDebuggerScreen$lambda$2(interfaceC53449i1) != null) {
                        interfaceC53449i1.setValue(null);
                        return;
                    }
                    Function0<Unit> function04 = function03;
                    if (function04 != null) {
                        function04.invoke();
                    }
                }
            };
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C21020d.m61607a(z14, (Function0) objMo12199O3, interfaceC3048aMo12172C, i17 & 14, 0);
        final Function0<Unit> function04 = function03;
        Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Color.INSTANCE.m13139i(), null, 2, null);
        InterfaceC3070c interfaceC3070cM12799b = InterfaceC3070c.INSTANCE.m12799b();
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12799b, false, interfaceC3048aMo12172C, 6);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM6778d);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        if (EventDebuggerScreen$lambda$2(interfaceC53449i1) != null) {
            interfaceC3048aMo12172C.mo12197N(-1715316520);
            ValidatedEvent validatedEventEventDebuggerScreen$lambda$2 = EventDebuggerScreen$lambda$2(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$4$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        interfaceC53449i1.setValue(null);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            EventDetails(validatedEventEventDebuggerScreen$lambda$2, (Function0) objMo12199O4, new Function1<String, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$4$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String eventJson) {
                    Intrinsics.checkNotNullParameter(eventJson, "eventJson");
                    interfaceC3438a1.mo14889c(new C81400d(eventJson, null, null, 6, null));
                    Toast.makeText(context, "Copied to clipboard!", 0).show();
                }
            }, interfaceC3048aMo12172C, 8);
            interfaceC3048aMo12172C.mo12221Z();
        } else if (!list.isEmpty()) {
            interfaceC3048aMo12172C.mo12197N(-1715316085);
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1<ValidatedEvent, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$4$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ValidatedEvent validatedEvent) {
                        invoke2(validatedEvent);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ValidatedEvent it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        interfaceC53449i1.setValue(it);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t4 = interfaceC3048aMo12172C.mo12268t(function02);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t4 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0<Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt$EventDebuggerScreen$4$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        function02.invoke();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12221Z();
            EventList(lazyListStateM7737c, list, i14, interfaceC53449i12, function1, (Function0) objMo12199O6, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 3136);
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            interfaceC3048aMo12172C.mo12197N(-1715315683);
            EmptyView(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.eg.clickstream.debugger.EventDebuggerSheetKt.EventDebuggerScreen.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws JsonIOException {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) throws JsonIOException {
                EventDebuggerSheetKt.EventDebuggerScreen(list, i14, z14, function04, function02, interfaceC3048a2, C53512x1.m167679a(i15 | 1), i16);
            }
        });
    }
}
