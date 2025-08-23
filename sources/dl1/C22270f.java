package dl1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import hm1.AbstractC32390b;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BookingServicingChangeCriteriaInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import re.BookingChangeFlightInputType;
import re.BookingServicingChangePresentation;

/* compiled from: BookingChange.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008d\u0001\u0010\u0015\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"", "url", "Lkotlin/Function2;", "Lre/g3;", "Lmd0/dp;", "", "onAction", "Lmd0/u40;", "contextInput", "Landroidx/compose/ui/Modifier;", "modifier", "", "allowTelemetry", "Lre/y;", "bookingChangeFlightInputType", "Lkotlin/Function0;", "onHeadsUpDismissAction", "Lkotlin/Function1;", "Lre/l2;", "onQuerySuccess", "isE2EUIFeatureEnabled", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lmd0/u40;Landroidx/compose/ui/Modifier;ZLre/y;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Lhm1/b;", "bookingChangeUrlHandler", "h", "(Lhm1/b;)Lmd0/dp;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dl1.f */
/* loaded from: classes18.dex */
public final class C22270f {
    /* JADX WARN: Removed duplicated region for block: B:103:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65136d(final java.lang.String r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super re.BookingServicingClientActionFragment, ? super md0.BookingServicingChangeCriteriaInput, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final md0.ContextInput r26, androidx.compose.p019ui.Modifier r27, boolean r28, re.BookingChangeFlightInputType r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function1<? super re.BookingServicingChangePresentation, kotlin.Unit> r31, boolean r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl1.C22270f.m65136d(java.lang.String, kotlin.jvm.functions.Function2, md0.u40, androidx.compose.ui.Modifier, boolean, re.y, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m65137e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m65138f(BookingServicingChangePresentation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m65139g(String str, Function2 function2, ContextInput contextInput, Modifier modifier, boolean z14, BookingChangeFlightInputType bookingChangeFlightInputType, Function0 function0, Function1 function1, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65136d(str, function2, contextInput, modifier, z14, bookingChangeFlightInputType, function0, function1, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final BookingServicingChangeCriteriaInput m65140h(@NotNull AbstractC32390b bookingChangeUrlHandler) {
        Intrinsics.checkNotNullParameter(bookingChangeUrlHandler, "bookingChangeUrlHandler");
        return bookingChangeUrlHandler.mo95920d(bookingChangeUrlHandler.mo95919c(C41063f.m123527n()), C41063f.m123527n());
    }
}
