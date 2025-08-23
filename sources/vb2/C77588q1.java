package vb2;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import xb2.AbstractC82429a;
import xb2.StringResInt;

/* compiled from: ToastActionView.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lvb2/j1;", "viewModel", "Lkotlin/Function1;", "Lxb2/a;", "", "onAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lvb2/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lxb2/b;", "toastMessage", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.q1 */
/* loaded from: classes19.dex */
public final class C77588q1 {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vb2/q1$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vb2.q1$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C77567j1 f316406a;

        public a(C77567j1 c77567j1) {
            this.f316406a = c77567j1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f316406a.m243370r3();
        }
    }

    /* renamed from: c */
    public static final void m243435c(@NotNull final C77567j1 viewModel, @NotNull final Function1<? super AbstractC82429a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-56116502);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-56116502, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.ShowToastAction (ToastActionView.kt:14)");
            }
            final InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.m243373w3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            StringResInt stringResIntM243436d = m243436d(interfaceC53426d3M242495c);
            interfaceC3048aMo12172C.mo12271u(1411418080);
            boolean zMo12268t = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vb2.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77588q1.m243437e(interfaceC53426d3M242495c, onAction, context, viewModel, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(stringResIntM243436d, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77588q1.m243438f(viewModel, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final StringResInt m243436d(InterfaceC53426d3<StringResInt> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final InterfaceC53418c0 m243437e(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Context context, C77567j1 c77567j1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        StringResInt stringResIntM243436d = m243436d(interfaceC53426d3);
        if (stringResIntM243436d != null) {
            String string = context.getString(stringResIntM243436d.getValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function1.invoke(new AbstractC82429a.OnToastAction(string, null, 2, null));
        }
        return new a(c77567j1);
    }

    /* renamed from: f */
    public static final Unit m243438f(C77567j1 c77567j1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243435c(c77567j1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
