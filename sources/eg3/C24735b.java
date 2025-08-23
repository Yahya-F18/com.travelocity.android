package eg3;

import androidx.compose.material.C2749h3;
import androidx.compose.material.InterfaceC2728d3;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoverTabSnackbarDisplayController.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Leg3/b;", "", "<init>", "()V", "Landroidx/compose/material/d3;", "snackbarData", "", "b", "(Landroidx/compose/material/d3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material/h3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/material/h3;", "()Landroidx/compose/material/h3;", "hostState", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eg3.b */
/* loaded from: classes6.dex */
public final class C24735b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2749h3 hostState = new C2749h3();

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C2749h3 getHostState() {
        return this.hostState;
    }

    /* renamed from: b */
    public final Object m73414b(@NotNull InterfaceC2728d3 interfaceC2728d3, @NotNull Continuation<? super Unit> continuation) {
        Object objM10859e = C2749h3.m10859e(this.hostState, interfaceC2728d3.getMessage(), null, null, continuation, 6, null);
        return objM10859e == C23268a.m68194g() ? objM10859e : Unit.f159932a;
    }
}
