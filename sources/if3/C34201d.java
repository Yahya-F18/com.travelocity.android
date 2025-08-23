package if3;

import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import jf3.AbstractC36591b;
import jf3.EnumC36592c;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lf3.AbstractC43826c;
import mf3.C52190b;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPlayerLifecycleEventObserver.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aH\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/media3/exoplayer/k;", "player", "Ln0/i1;", "", "isPlayerPausedByLifecycleEvent", "Lkotlin/Function1;", "Ljf3/b;", "Lkotlin/ParameterName;", "name", "action", "", "playerEventHandler", "Landroidx/lifecycle/w;", "b", "(Landroidx/media3/exoplayer/k;Ln0/i1;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/w;", "Llf3/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Ljf3/b$a;", "d", "(Llf3/c;)Ljf3/b$a;", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: if3.d */
/* loaded from: classes6.dex */
public final class C34201d {

    /* compiled from: EGDSPlayerLifecycleEventObserver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: if3.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f129896a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f129896a = iArr;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC4147w m101918b(@NotNull final InterfaceC4371k player, @NotNull final InterfaceC53449i1<Boolean> isPlayerPausedByLifecycleEvent, @NotNull final Function1<? super AbstractC36591b, Unit> playerEventHandler) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(isPlayerPausedByLifecycleEvent, "isPlayerPausedByLifecycleEvent");
        Intrinsics.checkNotNullParameter(playerEventHandler, "playerEventHandler");
        return new InterfaceC4139u() { // from class: if3.c
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C34201d.m101919c(player, isPlayerPausedByLifecycleEvent, playerEventHandler, interfaceC4149x, aVar);
            }
        };
    }

    /* renamed from: c */
    public static final void m101919c(InterfaceC4371k interfaceC4371k, InterfaceC53449i1 interfaceC53449i1, Function1 function1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i14 = a.f129896a[event.ordinal()];
        if (i14 == 1) {
            if (interfaceC4371k.mo70615F() || !((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                return;
            }
            interfaceC53449i1.setValue(Boolean.FALSE);
            function1.invoke(m101920d(new AbstractC43826c.Play(null, 1, null)));
            function1.invoke(m101920d(C52190b.f208905a.m164207j(interfaceC4371k) ? new AbstractC43826c.Mute(null, 1, null) : new AbstractC43826c.UnMute(null, 1, null)));
            return;
        }
        if (i14 != 2) {
            if (i14 != 3) {
                return;
            }
            interfaceC4371k.stop();
            interfaceC4371k.release();
            return;
        }
        if (interfaceC4371k.mo70615F()) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            function1.invoke(m101920d(new AbstractC43826c.Pause(null, 1, null)));
        }
    }

    /* renamed from: d */
    public static final AbstractC36591b.OnClick m101920d(AbstractC43826c abstractC43826c) {
        return new AbstractC36591b.OnClick(abstractC43826c, EnumC36592c.f140384e);
    }
}
