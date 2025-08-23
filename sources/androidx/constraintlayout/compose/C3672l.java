package androidx.constraintlayout.compose;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintLayoutTag.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\f\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "layoutId", "tag", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/j0;", "", "b", "(Landroidx/compose/ui/layout/j0;)Ljava/lang/Object;", "constraintLayoutTag", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "constraintLayoutId", "compose_release"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.l */
/* loaded from: classes.dex */
public final class C3672l {

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "<anonymous>", "(Landroidx/compose/ui/platform/r1;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.l$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f20341d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f20341d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            Intrinsics.checkNotNullParameter(c3523r1, "$this$null");
            c3523r1.m15214d("constraintLayoutId");
            c3523r1.m15215e(this.f20341d);
        }
    }

    /* renamed from: a */
    public static final Object m15704a(@NotNull InterfaceC3318j0 interfaceC3318j0) {
        Intrinsics.checkNotNullParameter(interfaceC3318j0, "<this>");
        Object objMo14135a = interfaceC3318j0.mo14135a();
        InterfaceC3674m interfaceC3674m = objMo14135a instanceof InterfaceC3674m ? (InterfaceC3674m) objMo14135a : null;
        if (interfaceC3674m == null) {
            return null;
        }
        return interfaceC3674m.getConstraintLayoutId();
    }

    /* renamed from: b */
    public static final Object m15705b(@NotNull InterfaceC3318j0 interfaceC3318j0) {
        Intrinsics.checkNotNullParameter(interfaceC3318j0, "<this>");
        Object objMo14135a = interfaceC3318j0.mo14135a();
        InterfaceC3674m interfaceC3674m = objMo14135a instanceof InterfaceC3674m ? (InterfaceC3674m) objMo14135a : null;
        if (interfaceC3674m == null) {
            return null;
        }
        return interfaceC3674m.getConstraintLayoutTag();
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m15706c(@NotNull Modifier modifier, @NotNull String layoutId, String str) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(layoutId, "layoutId");
        if (str == null) {
            return C3352y.m14165b(modifier, layoutId);
        }
        return modifier.then(new ConstraintLayoutTag(str, layoutId, C3513p1.m15203b() ? new a(layoutId) : C3513p1.m15202a()));
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m15707d(Modifier modifier, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return m15706c(modifier, str, str2);
    }
}
