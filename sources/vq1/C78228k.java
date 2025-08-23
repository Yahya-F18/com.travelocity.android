package vq1;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Conditional.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a2\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a2\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003¢\u0006\u0002\b\u0004¢\u0006\u0004\b\t\u0010\n\u001aO\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003¢\u0006\u0002\b\u00042\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003¢\u0006\u0002\b\u0004¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003¢\u0006\u0002\b\u00042\u001b\b\u0002\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0003¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", ConditionalElement.JSON_PROPERTY_CONDITION, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "modifier", "d", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "composableModifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "ifTrue", "ifFalse", "e", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "b", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq1.k */
/* loaded from: classes18.dex */
public final class C78228k {

    /* compiled from: Conditional.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vq1.k$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f320481d;

        /* renamed from: e */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Modifier> f320482e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, ? extends Modifier> function3) {
            this.f320481d = z14;
            this.f320482e = function3;
        }

        /* renamed from: a */
        public final Modifier m245704a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(858117931);
            if (C3049b.m12463J()) {
                C3049b.m12472S(858117931, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.composedConditional.<anonymous> (Conditional.kt:26)");
            }
            if (this.f320481d) {
                composed = composed.then(this.f320482e.invoke(Modifier.INSTANCE, interfaceC3048a, 6));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m245704a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Conditional.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vq1.k$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f320483d;

        /* renamed from: e */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Modifier> f320484e;

        /* renamed from: f */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Modifier> f320485f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(boolean z14, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, ? extends Modifier> function3, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, ? extends Modifier> function32) {
            this.f320483d = z14;
            this.f320484e = function3;
            this.f320485f = function32;
        }

        /* renamed from: a */
        public final Modifier m245705a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1428849493);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1428849493, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.composedConditional.<anonymous> (Conditional.kt:62)");
            }
            if (this.f320483d) {
                interfaceC3048a.mo12271u(1283587202);
                composed = composed.then(this.f320484e.invoke(Modifier.INSTANCE, interfaceC3048a, 6));
                interfaceC3048a.mo12262r();
            } else if (this.f320485f != null) {
                interfaceC3048a.mo12271u(1283651713);
                composed = composed.then(this.f320485f.invoke(Modifier.INSTANCE, interfaceC3048a, 6));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1283695764);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m245705a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m245698a(@NotNull Modifier modifier, boolean z14, @NotNull Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, ? extends Modifier> composableModifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(composableModifier, "composableModifier");
        return C3093f.m12880c(modifier, null, new a(z14, composableModifier), 1, null);
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m245699b(@NotNull Modifier modifier, boolean z14, @NotNull Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, ? extends Modifier> ifTrue, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, ? extends Modifier> function3) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(ifTrue, "ifTrue");
        return C3093f.m12880c(modifier, null, new b(z14, ifTrue, function3), 1, null);
    }

    /* renamed from: c */
    public static /* synthetic */ Modifier m245700c(Modifier modifier, boolean z14, Function3 function3, Function3 function32, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function32 = null;
        }
        return m245699b(modifier, z14, function3, function32);
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m245701d(@NotNull Modifier modifier, boolean z14, @NotNull Function1<? super Modifier, ? extends Modifier> modifier2) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(modifier2, "modifier");
        return z14 ? modifier.then(modifier2.invoke(Modifier.INSTANCE)) : modifier;
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m245702e(@NotNull Modifier modifier, boolean z14, @NotNull Function1<? super Modifier, ? extends Modifier> ifTrue, Function1<? super Modifier, ? extends Modifier> function1) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(ifTrue, "ifTrue");
        return z14 ? modifier.then(ifTrue.invoke(Modifier.INSTANCE)) : function1 != null ? modifier.then(function1.invoke(Modifier.INSTANCE)) : modifier;
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m245703f(Modifier modifier, boolean z14, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function12 = null;
        }
        return m245702e(modifier, z14, function1, function12);
    }
}
