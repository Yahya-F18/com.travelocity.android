package if3;

import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4147w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jf3.AbstractC36591b;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPlayerLifecycleEventObserver.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR=\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020!0\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lif3/b;", "Lif3/e;", "<init>", "()V", "Landroidx/media3/exoplayer/k;", "player", "Landroidx/lifecycle/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/media3/exoplayer/k;)Landroidx/lifecycle/w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ln0/i1;", "b", "Ln0/i1;", "e", "()Ln0/i1;", "g", "(Ln0/i1;)V", "isPlayerPausedByLifecycleEvent", "Lkotlin/Function1;", "Ljf3/b;", "Lkotlin/ParameterName;", "name", "action", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;)V", "playerEventHandler", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: if3.b */
/* loaded from: classes6.dex */
public final /* data */ class C34199b implements InterfaceC34202e {

    /* renamed from: b, reason: from kotlin metadata */
    public static InterfaceC53449i1<Boolean> isPlayerPausedByLifecycleEvent;

    /* renamed from: c, reason: from kotlin metadata */
    public static Function1<? super AbstractC36591b, Unit> playerEventHandler;

    /* renamed from: a */
    @NotNull
    public static final C34199b f129889a = new C34199b();

    /* renamed from: d */
    public static final int f129892d = 8;

    /* renamed from: c */
    public static final Unit m101911c(AbstractC4126q.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // if3.InterfaceC34202e
    @NotNull
    /* renamed from: a */
    public InterfaceC4147w mo101912a(@NotNull InterfaceC4371k player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return (isPlayerPausedByLifecycleEvent == null || playerEventHandler == null) ? C34205h.m101922b(player, false, new Function1() { // from class: if3.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C34199b.m101911c((AbstractC4126q.a) obj);
            }
        }) : C34201d.m101918b(player, m101914e(), m101913d());
    }

    @NotNull
    /* renamed from: d */
    public final Function1<AbstractC36591b, Unit> m101913d() {
        Function1 function1 = playerEventHandler;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.m123828w("playerEventHandler");
        return null;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53449i1<Boolean> m101914e() {
        InterfaceC53449i1<Boolean> interfaceC53449i1 = isPlayerPausedByLifecycleEvent;
        if (interfaceC53449i1 != null) {
            return interfaceC53449i1;
        }
        Intrinsics.m123828w("isPlayerPausedByLifecycleEvent");
        return null;
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof C34199b);
    }

    /* renamed from: f */
    public final void m101915f(@NotNull Function1<? super AbstractC36591b, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        playerEventHandler = function1;
    }

    /* renamed from: g */
    public final void m101916g(@NotNull InterfaceC53449i1<Boolean> interfaceC53449i1) {
        Intrinsics.checkNotNullParameter(interfaceC53449i1, "<set-?>");
        isPlayerPausedByLifecycleEvent = interfaceC53449i1;
    }

    public int hashCode() {
        return -1937246895;
    }

    @NotNull
    public String toString() {
        return "DefaultExoPlayerLifecycleObserverFactory";
    }
}
