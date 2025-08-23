package if3;

import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyPlayerLifecycleEventObserver.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aB\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/media3/exoplayer/k;", "player", "", "autoPlay", "Lkotlin/Function1;", "Landroidx/lifecycle/q$a;", "Lkotlin/ParameterName;", "name", "event", "", "lifecycleEvent", "Landroidx/lifecycle/w;", "b", "(Landroidx/media3/exoplayer/k;ZLkotlin/jvm/functions/Function1;)Landroidx/lifecycle/w;", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: if3.h */
/* loaded from: classes6.dex */
public final class C34205h {

    /* compiled from: LegacyPlayerLifecycleEventObserver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: if3.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f129902a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC4126q.a.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f129902a = iArr;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC4147w m101922b(@NotNull final InterfaceC4371k player, final boolean z14, @NotNull final Function1<? super AbstractC4126q.a, Unit> lifecycleEvent) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(lifecycleEvent, "lifecycleEvent");
        return new InterfaceC4139u() { // from class: if3.g
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C34205h.m101923c(player, z14, lifecycleEvent, interfaceC4149x, aVar);
            }
        };
    }

    /* renamed from: c */
    public static final void m101923c(InterfaceC4371k interfaceC4371k, boolean z14, Function1 function1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i14 = a.f129902a[event.ordinal()];
        if (i14 == 1) {
            interfaceC4371k.mo20946Q(z14);
            function1.invoke(AbstractC4126q.a.ON_START);
            return;
        }
        if (i14 == 2) {
            function1.invoke(AbstractC4126q.a.ON_RESUME);
            return;
        }
        if (i14 == 3) {
            function1.invoke(AbstractC4126q.a.ON_STOP);
            return;
        }
        if (i14 == 4) {
            if (interfaceC4371k.mo70615F()) {
                interfaceC4371k.mo70624c();
            }
            function1.invoke(AbstractC4126q.a.ON_PAUSE);
        } else {
            if (i14 != 5) {
                return;
            }
            interfaceC4371k.stop();
            function1.invoke(AbstractC4126q.a.ON_DESTROY);
        }
    }
}
