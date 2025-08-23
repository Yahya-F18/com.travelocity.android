package kotlin;

import android.os.Bundle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: Navigator.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\u000b,B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0014\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00028\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010)R$\u0010/\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b,\u00100¨\u00061"}, m122960d2 = {"Li7/j0;", "Li7/u;", "D", "", "<init>", "()V", "Li7/l0;", "state", "", PhoneLaunchActivity.TAG, "(Li7/l0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/u;", "", "Li7/n;", "entries", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "e", "(Ljava/util/List;Li7/d0;Li7/j0$a;)V", "backStackEntry", "g", "(Li7/n;)V", "destination", "Landroid/os/Bundle;", "args", "d", "(Li7/u;Landroid/os/Bundle;Li7/d0;Li7/j0$a;)Li7/u;", "popUpTo", "", "savedState", "j", "(Li7/n;Z)V", "k", "()Z", "i", "()Landroid/os/Bundle;", "h", "(Landroid/os/Bundle;)V", "Li7/l0;", "_state", "<set-?>", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isAttached", "()Li7/l0;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.j0 */
/* loaded from: classes12.dex */
public abstract class AbstractC33737j0<D extends C33752u> {

    /* renamed from: a, reason: from kotlin metadata */
    public AbstractC33741l0 _state;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isAttached;

    /* compiled from: Navigator.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Li7/j0$a;", "", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.j0$a */
    public interface a {
    }

    /* compiled from: Navigator.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Li7/j0$b;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention
    /* renamed from: i7.j0$b */
    public @interface b {
        String value();
    }

    /* compiled from: Navigator.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Li7/u;", "D", "Li7/n;", "backStackEntry", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;)Li7/n;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.j0$c */
    public static final class c extends Lambda implements Function1<C33744n, C33744n> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC33737j0<D> f127411d;

        /* renamed from: e */
        public final /* synthetic */ C33725d0 f127412e;

        /* renamed from: f */
        public final /* synthetic */ a f127413f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC33737j0<D> abstractC33737j0, C33725d0 c33725d0, a aVar) {
            super(1);
            this.f127411d = abstractC33737j0;
            this.f127412e = c33725d0;
            this.f127413f = aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C33744n invoke(@NotNull C33744n backStackEntry) {
            C33752u c33752uMo100025d;
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            C33752u c33752uM100215f = backStackEntry.getDestination();
            if (c33752uM100215f == null) {
                c33752uM100215f = null;
            }
            if (c33752uM100215f == null || (c33752uMo100025d = this.f127411d.mo100025d(c33752uM100215f, backStackEntry.getArguments(), this.f127412e, this.f127413f)) == null) {
                return null;
            }
            return Intrinsics.m123810e(c33752uMo100025d, c33752uM100215f) ? backStackEntry : this.f127411d.m100162b().mo100191a(c33752uMo100025d, c33752uMo100025d.m100390n(backStackEntry.getArguments()));
        }
    }

    /* compiled from: Navigator.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Li7/u;", "D", "Li7/e0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/e0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.j0$d */
    public static final class d extends Lambda implements Function1<C33727e0, Unit> {

        /* renamed from: d */
        public static final d f127414d = new d();

        public d() {
            super(1);
        }

        /* renamed from: a */
        public final void m100171a(@NotNull C33727e0 navOptions) {
            Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
            navOptions.m100086f(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33727e0 c33727e0) {
            m100171a(c33727e0);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public abstract D mo100024a();

    @NotNull
    /* renamed from: b */
    public final AbstractC33741l0 m100162b() {
        AbstractC33741l0 abstractC33741l0 = this._state;
        if (abstractC33741l0 != null) {
            return abstractC33741l0;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    /* renamed from: d */
    public C33752u mo100025d(@NotNull D destination, Bundle args, C33725d0 navOptions, a navigatorExtras) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return destination;
    }

    /* renamed from: e */
    public void mo100164e(@NotNull List<C33744n> entries, C33725d0 navOptions, a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator it = SequencesKt___SequencesKt.m130140t(SequencesKt___SequencesKt.m130121A(CollectionsKt.m123333h0(entries), new c(this, navOptions, navigatorExtras))).iterator();
        while (it.hasNext()) {
            m100162b().mo100199i((C33744n) it.next());
        }
    }

    /* renamed from: f */
    public void mo100165f(@NotNull AbstractC33741l0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._state = state;
        this.isAttached = true;
    }

    /* renamed from: g */
    public void mo100166g(@NotNull C33744n backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        C33752u c33752uM100215f = backStackEntry.getDestination();
        if (c33752uM100215f == null) {
            c33752uM100215f = null;
        }
        if (c33752uM100215f == null) {
            return;
        }
        mo100025d(c33752uM100215f, null, C90413f0.m100093a(d.f127414d), null);
        m100162b().m100196f(backStackEntry);
    }

    /* renamed from: h */
    public void mo100167h(@NotNull Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
    }

    /* renamed from: i */
    public Bundle mo100168i() {
        return null;
    }

    /* renamed from: j */
    public void mo100169j(@NotNull C33744n popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        List<C33744n> value = m100162b().m100192b().getValue();
        if (!value.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + value).toString());
        }
        ListIterator<C33744n> listIterator = value.listIterator(value.size());
        C33744n c33744nPrevious = null;
        while (mo100026k()) {
            c33744nPrevious = listIterator.previous();
            if (Intrinsics.m123810e(c33744nPrevious, popUpTo)) {
                break;
            }
        }
        if (c33744nPrevious != null) {
            m100162b().mo100197g(c33744nPrevious, savedState);
        }
    }

    /* renamed from: k */
    public boolean mo100026k() {
        return true;
    }
}
