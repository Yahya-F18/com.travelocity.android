package p338j7;

import androidx.compose.p019ui.window.C3632f;
import androidx.compose.p019ui.window.EnumC3641o;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC33737j0;
import kotlin.C33725d0;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.InterfaceC33726e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogNavigator.kt */
@AbstractC33737j0.b("dialog")
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001a\u0010\tR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\""}, m122960d2 = {"Lj7/g;", "Li7/j0;", "Lj7/g$b;", "<init>", "()V", "Li7/n;", "backStackEntry", "", "m", "(Li7/n;)V", "", "entries", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "e", "(Ljava/util/List;Li7/d0;Li7/j0$a;)V", "l", "()Lj7/g$b;", "popUpTo", "", "savedState", "j", "(Li7/n;Z)V", "entry", "o", "Law3/s0;", "n", "()Law3/s0;", "backStack", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "navigation-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.g */
/* loaded from: classes12.dex */
public final class C36205g extends AbstractC33737j0<b> {
    @Override // kotlin.AbstractC33737j0
    /* renamed from: e */
    public void mo100164e(@NotNull List<C33744n> entries, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            m100162b().mo100199i((C33744n) it.next());
        }
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: j */
    public void mo100169j(@NotNull C33744n popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        m100162b().mo100198h(popUpTo, savedState);
    }

    @Override // kotlin.AbstractC33737j0
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public b mo100024a() {
        return new b(this, null, C36201c.f138860a.m108267a(), 2, null);
    }

    /* renamed from: m */
    public final void m108281m(@NotNull C33744n backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        m100162b().mo100198h(backStackEntry, false);
    }

    @NotNull
    /* renamed from: n */
    public final InterfaceC5625s0<List<C33744n>> m108282n() {
        return m100162b().m100192b();
    }

    /* renamed from: o */
    public final void m108283o(@NotNull C33744n entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        m100162b().mo100195e(entry);
    }

    /* compiled from: DialogNavigator.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lj7/g$b;", "Li7/u;", "Li7/e;", "Lj7/g;", "navigator", "Landroidx/compose/ui/window/f;", "dialogProperties", "Lkotlin/Function1;", "Li7/n;", "", "content", "<init>", "(Lj7/g;Landroidx/compose/ui/window/f;Lkotlin/jvm/functions/Function3;)V", "o", "Landroidx/compose/ui/window/f;", "L", "()Landroidx/compose/ui/window/f;", "p", "Lkotlin/jvm/functions/Function3;", "K", "()Lkotlin/jvm/functions/Function3;", "navigation-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.g$b */
    public static final class b extends C33752u implements InterfaceC33726e {

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public final C3632f dialogProperties;

        /* renamed from: p, reason: from kotlin metadata */
        @NotNull
        public final Function3<C33744n, InterfaceC3048a, Integer, Unit> content;

        public /* synthetic */ b(C36205g c36205g, C3632f c3632f, Function3 function3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(c36205g, (i14 & 2) != 0 ? new C3632f(false, false, (EnumC3641o) null, 7, (DefaultConstructorMarker) null) : c3632f, function3);
        }

        @NotNull
        /* renamed from: K */
        public final Function3<C33744n, InterfaceC3048a, Integer, Unit> m108284K() {
            return this.content;
        }

        @NotNull
        /* renamed from: L, reason: from getter */
        public final C3632f getDialogProperties() {
            return this.dialogProperties;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull C36205g navigator, @NotNull C3632f dialogProperties, @NotNull Function3<? super C33744n, ? super InterfaceC3048a, ? super Integer, Unit> content) {
            super(navigator);
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            Intrinsics.checkNotNullParameter(dialogProperties, "dialogProperties");
            Intrinsics.checkNotNullParameter(content, "content");
            this.dialogProperties = dialogProperties;
            this.content = content;
        }
    }
}
