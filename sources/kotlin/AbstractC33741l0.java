package kotlin;

import android.os.Bundle;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigatorState.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\bR\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\"\u0010)\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R#\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d0*8\u0006¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b\u001e\u0010,R#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0*8\u0006¢\u0006\f\n\u0004\b\u0016\u0010+\u001a\u0004\b\"\u0010,¨\u0006/"}, m122960d2 = {"Li7/l0;", "", "<init>", "()V", "Li7/n;", "backStackEntry", "", "i", "(Li7/n;)V", "j", "Li7/u;", "destination", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;Landroid/os/Bundle;)Li7/n;", "popUpTo", "", "saveState", "g", "(Li7/n;Z)V", "h", PhoneLaunchActivity.TAG, "entry", "e", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "backStackLock", "Law3/e0;", "", "b", "Law3/e0;", "_backStack", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "_transitionsInProgress", "d", "Z", "()Z", "k", "(Z)V", "isNavigating", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "backStack", "transitionsInProgress", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.l0 */
/* loaded from: classes12.dex */
public abstract class AbstractC33741l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ReentrantLock backStackLock = new ReentrantLock(true);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<C33744n>> _backStack;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Set<C33744n>> _transitionsInProgress;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isNavigating;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<C33744n>> backStack;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Set<C33744n>> transitionsInProgress;

    public AbstractC33741l0() {
        InterfaceC5597e0<List<C33744n>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._backStack = interfaceC5597e0M25784a;
        InterfaceC5597e0<Set<C33744n>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C41081x.m123629e());
        this._transitionsInProgress = interfaceC5597e0M25784a2;
        this.backStack = C5608k.m25678b(interfaceC5597e0M25784a);
        this.transitionsInProgress = C5608k.m25678b(interfaceC5597e0M25784a2);
    }

    @NotNull
    /* renamed from: a */
    public abstract C33744n mo100191a(@NotNull C33752u destination, Bundle arguments);

    @NotNull
    /* renamed from: b */
    public final InterfaceC5625s0<List<C33744n>> m100192b() {
        return this.backStack;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC5625s0<Set<C33744n>> m100193c() {
        return this.transitionsInProgress;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsNavigating() {
        return this.isNavigating;
    }

    /* renamed from: e */
    public void mo100195e(@NotNull C33744n entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        InterfaceC5597e0<Set<C33744n>> interfaceC5597e0 = this._transitionsInProgress;
        interfaceC5597e0.setValue(C41082y.m123636l(interfaceC5597e0.getValue(), entry));
    }

    /* renamed from: f */
    public void m100196f(@NotNull C33744n backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        InterfaceC5597e0<List<C33744n>> interfaceC5597e0 = this._backStack;
        interfaceC5597e0.setValue(CollectionsKt.m123320W0(CollectionsKt.m123316S0(interfaceC5597e0.getValue(), CollectionsKt.m123304G0(this._backStack.getValue())), backStackEntry));
    }

    /* renamed from: g */
    public void mo100197g(@NotNull C33744n popUpTo, boolean saveState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            InterfaceC5597e0<List<C33744n>> interfaceC5597e0 = this._backStack;
            List<C33744n> value = interfaceC5597e0.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (Intrinsics.m123810e((C33744n) obj, popUpTo)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            interfaceC5597e0.setValue(arrayList);
            Unit unit = Unit.f159932a;
            reentrantLock.unlock();
        } catch (Throwable th4) {
            reentrantLock.unlock();
            throw th4;
        }
    }

    /* renamed from: h */
    public void mo100198h(@NotNull C33744n popUpTo, boolean saveState) {
        C33744n c33744nPrevious;
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        InterfaceC5597e0<Set<C33744n>> interfaceC5597e0 = this._transitionsInProgress;
        interfaceC5597e0.setValue(C41082y.m123638n(interfaceC5597e0.getValue(), popUpTo));
        List<C33744n> value = this.backStack.getValue();
        ListIterator<C33744n> listIterator = value.listIterator(value.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                c33744nPrevious = null;
                break;
            }
            c33744nPrevious = listIterator.previous();
            C33744n c33744n = c33744nPrevious;
            if (!Intrinsics.m123810e(c33744n, popUpTo) && this.backStack.getValue().lastIndexOf(c33744n) < this.backStack.getValue().lastIndexOf(popUpTo)) {
                break;
            }
        }
        C33744n c33744n2 = c33744nPrevious;
        if (c33744n2 != null) {
            InterfaceC5597e0<Set<C33744n>> interfaceC5597e02 = this._transitionsInProgress;
            interfaceC5597e02.setValue(C41082y.m123638n(interfaceC5597e02.getValue(), c33744n2));
        }
        mo100197g(popUpTo, saveState);
    }

    /* renamed from: i */
    public void mo100199i(@NotNull C33744n backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            InterfaceC5597e0<List<C33744n>> interfaceC5597e0 = this._backStack;
            interfaceC5597e0.setValue(CollectionsKt.m123320W0(interfaceC5597e0.getValue(), backStackEntry));
            Unit unit = Unit.f159932a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: j */
    public void m100200j(@NotNull C33744n backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        C33744n c33744n = (C33744n) CollectionsKt.m123306I0(this.backStack.getValue());
        if (c33744n != null) {
            InterfaceC5597e0<Set<C33744n>> interfaceC5597e0 = this._transitionsInProgress;
            interfaceC5597e0.setValue(C41082y.m123638n(interfaceC5597e0.getValue(), c33744n));
        }
        InterfaceC5597e0<Set<C33744n>> interfaceC5597e02 = this._transitionsInProgress;
        interfaceC5597e02.setValue(C41082y.m123638n(interfaceC5597e02.getValue(), backStackEntry));
        mo100199i(backStackEntry);
    }

    /* renamed from: k */
    public final void m100201k(boolean z14) {
        this.isNavigating = z14;
    }
}
