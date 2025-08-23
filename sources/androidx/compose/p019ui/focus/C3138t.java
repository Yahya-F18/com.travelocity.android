package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusProperties.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/r;", "", "Lkotlin/ExtensionFunctionType;", "scope", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.t */
/* loaded from: classes.dex */
public final class C3138t {

    /* compiled from: FocusProperties.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.t$a */
    public static final class a implements InterfaceC3142x, FunctionAdapter {

        /* renamed from: d */
        public final /* synthetic */ Function1 f18029d;

        public a(Function1 function1) {
            this.f18029d = function1;
        }

        @Override // androidx.compose.p019ui.focus.InterfaceC3142x
        /* renamed from: a */
        public final /* synthetic */ void mo13086a(InterfaceC3136r interfaceC3136r) {
            this.f18029d.invoke(interfaceC3136r);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC3142x) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f18029d;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m13085a(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC3136r, Unit> function1) {
        return modifier.then(new FocusPropertiesElement(new a(function1)));
    }
}
