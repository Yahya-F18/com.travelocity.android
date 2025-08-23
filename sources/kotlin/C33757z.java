package kotlin;

import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC33737j0;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavGraphNavigator.kt */
@AbstractC33737j0.b("navigation")
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0011\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Li7/z;", "Li7/j0;", "Li7/x;", "Li7/k0;", "navigatorProvider", "<init>", "(Li7/k0;)V", "l", "()Li7/x;", "", "Li7/n;", "entries", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "", "e", "(Ljava/util/List;Li7/d0;Li7/j0$a;)V", "entry", "m", "(Li7/n;Li7/d0;Li7/j0$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li7/k0;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.z */
/* loaded from: classes12.dex */
public class C33757z extends AbstractC33737j0<C33755x> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C33739k0 navigatorProvider;

    public C33757z(@NotNull C33739k0 navigatorProvider) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: e */
    public void mo100164e(@NotNull List<C33744n> entries, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator<C33744n> it = entries.iterator();
        while (it.hasNext()) {
            m100430m(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // kotlin.AbstractC33737j0
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C33755x mo100024a() {
        return new C33755x(this);
    }

    /* renamed from: m */
    public final void m100430m(C33744n entry, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        C33755x c33755x = (C33755x) entry.getDestination();
        Bundle arguments = entry.getArguments();
        int startDestId = c33755x.getStartDestId();
        String startDestinationRoute = c33755x.getStartDestinationRoute();
        if (startDestId == 0 && startDestinationRoute == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + c33755x.mo100394t()).toString());
        }
        C33752u c33752uM100413Q = startDestinationRoute != null ? c33755x.m100413Q(startDestinationRoute, false) : c33755x.m100411N(startDestId, false);
        if (c33752uM100413Q != null) {
            this.navigatorProvider.mo100178e(c33752uM100413Q.getNavigatorName()).mo100164e(C41062e.m123518e(m100162b().mo100191a(c33752uM100413Q, c33752uM100413Q.m100390n(arguments))), navOptions, navigatorExtras);
            return;
        }
        throw new IllegalArgumentException("navigation destination " + c33755x.m100415S() + " is not a direct child of this NavGraph");
    }
}
