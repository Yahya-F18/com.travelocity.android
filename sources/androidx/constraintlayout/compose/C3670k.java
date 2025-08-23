package androidx.constraintlayout.compose;

import androidx.compose.p019ui.layout.InterfaceC3291a0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R(\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Landroidx/constraintlayout/compose/k;", "Landroidx/compose/ui/layout/a0;", "Landroidx/constraintlayout/compose/g;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/f;", "", "Lkotlin/ExtensionFunctionType;", "constrain", "<init>", "(Landroidx/constraintlayout/compose/g;Lkotlin/jvm/functions/Function1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Landroidx/constraintlayout/compose/g;", "b", "()Landroidx/constraintlayout/compose/g;", "e", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "Ljava/lang/Object;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "()Ljava/lang/Object;", "layoutId", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.k */
/* loaded from: classes.dex */
public final class C3670k implements InterfaceC3291a0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C3662g ref;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3660f, Unit> constrain;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Object layoutId;

    /* JADX WARN: Multi-variable type inference failed */
    public C3670k(@NotNull C3662g ref, @NotNull Function1<? super C3660f, Unit> constrain) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(constrain, "constrain");
        this.ref = ref;
        this.constrain = constrain;
        this.layoutId = ref.getId();
    }

    @NotNull
    /* renamed from: a */
    public final Function1<C3660f, Unit> m15695a() {
        return this.constrain;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C3662g getRef() {
        return this.ref;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3291a0
    @NotNull
    /* renamed from: d1, reason: from getter */
    public Object getLayoutId() {
        return this.layoutId;
    }

    public boolean equals(Object other) {
        if (!(other instanceof C3670k)) {
            return false;
        }
        C3670k c3670k = (C3670k) other;
        return Intrinsics.m123810e(this.ref.getId(), c3670k.ref.getId()) && Intrinsics.m123810e(this.constrain, c3670k.constrain);
    }

    public int hashCode() {
        return (this.ref.getId().hashCode() * 31) + this.constrain.hashCode();
    }
}
