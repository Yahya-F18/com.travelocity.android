package qr1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;

/* compiled from: MarkData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000b\u001a\u00020\u0003*\u00020\n2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u0001*\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lke/n2;", "Lmd0/uh1;", "sizeOverride", "Lqr1/o;", "i", "(Lke/n2;Lmd0/uh1;)Lqr1/o;", "", "contentDescriptionOverride", "j", "(Lke/n2;Lmd0/uh1;Ljava/lang/String;)Lqr1/o;", "Loy/n7$d;", "k", "(Loy/n7$d;Lmd0/uh1;)Lqr1/o;", "Landroidx/compose/ui/Modifier;", "modifier", "markData", "", "tint", "", "includePadding", "testTag", "Lkotlin/Function0;", "", "onResourceIdResolved", "d", "(Landroidx/compose/ui/Modifier;Lqr1/o;Ljava/lang/Integer;ZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "h", "(Ljava/lang/String;)Lmd0/uh1;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qr1.s */
/* loaded from: classes18.dex */
public final class C62974s {
    /* JADX WARN: Removed duplicated region for block: B:103:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195993d(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final qr1.C62970o r23, java.lang.Integer r24, boolean r25, java.lang.String r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qr1.C62974s.m195993d(androidx.compose.ui.Modifier, qr1.o, java.lang.Integer, boolean, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m195994e(Modifier modifier, C62970o c62970o, Integer num, boolean z14, String str, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195993d(modifier, c62970o, num, z14, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m195995f(Modifier modifier, C62970o c62970o, Integer num, boolean z14, String str, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195993d(modifier, c62970o, num, z14, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m195996g(Modifier modifier, C62970o c62970o, Integer num, boolean z14, String str, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195993d(modifier, c62970o, num, z14, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final uh1 m195997h(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Intrinsics.m123810e(str, "UitkMarkSize.LARGE") ? uh1.LARGE : uh1.SMALL;
    }

    @NotNull
    /* renamed from: i */
    public static final C62970o m195998i(@NotNull Mark mark, uh1 uh1Var) {
        Intrinsics.checkNotNullParameter(mark, "<this>");
        String token = mark.getToken();
        String description = mark.getDescription();
        if (uh1Var == null) {
            uh1Var = uh1.SMALL;
        }
        return new C62970o(token, description, uh1Var);
    }

    @NotNull
    /* renamed from: j */
    public static final C62970o m195999j(@NotNull Mark mark, uh1 uh1Var, @NotNull String contentDescriptionOverride) {
        Intrinsics.checkNotNullParameter(mark, "<this>");
        Intrinsics.checkNotNullParameter(contentDescriptionOverride, "contentDescriptionOverride");
        String token = mark.getToken();
        if (uh1Var == null) {
            uh1Var = uh1.SMALL;
        }
        return new C62970o(token, contentDescriptionOverride, uh1Var);
    }

    @NotNull
    /* renamed from: k */
    public static final C62970o m196000k(@NotNull LodgingEnrichedMessage.Mark mark, uh1 uh1Var) {
        Intrinsics.checkNotNullParameter(mark, "<this>");
        String id4 = mark.getId();
        String description = mark.getDescription();
        if (uh1Var == null) {
            uh1Var = uh1.SMALL;
        }
        return new C62970o(id4, description, uh1Var);
    }

    /* renamed from: l */
    public static /* synthetic */ C62970o m196001l(Mark mark, uh1 uh1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uh1Var = null;
        }
        return m195998i(mark, uh1Var);
    }

    /* renamed from: m */
    public static /* synthetic */ C62970o m196002m(Mark mark, uh1 uh1Var, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uh1Var = null;
        }
        if ((i14 & 2) != 0) {
            str = mark.getDescription();
        }
        return m195999j(mark, uh1Var, str);
    }
}
