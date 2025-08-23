package p338j7;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC33737j0;
import kotlin.C33725d0;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposeNavigator.kt */
@AbstractC33737j0.b("composable")
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lj7/d;", "Li7/j0;", "Lj7/d$b;", "<init>", "()V", "", "Li7/n;", "entries", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "", "e", "(Ljava/util/List;Li7/d0;Li7/j0$a;)V", "l", "()Lj7/d$b;", "popUpTo", "", "savedState", "j", "(Li7/n;Z)V", "entry", "m", "(Li7/n;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "navigation-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.d */
/* loaded from: classes12.dex */
public final class C36202d extends AbstractC33737j0<b> {

    /* compiled from: ComposeNavigator.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lj7/d$b;", "Li7/u;", "Lj7/d;", "navigator", "Lkotlin/Function1;", "Li7/n;", "", "content", "<init>", "(Lj7/d;Lkotlin/jvm/functions/Function3;)V", "o", "Lkotlin/jvm/functions/Function3;", "K", "()Lkotlin/jvm/functions/Function3;", "navigation-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.d$b */
    public static final class b extends C33752u {

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public final Function3<C33744n, InterfaceC3048a, Integer, Unit> content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull C36202d navigator, @NotNull Function3<? super C33744n, ? super InterfaceC3048a, ? super Integer, Unit> content) {
            super(navigator);
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        @NotNull
        /* renamed from: K */
        public final Function3<C33744n, InterfaceC3048a, Integer, Unit> m108271K() {
            return this.content;
        }
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: e */
    public void mo100164e(@NotNull List<C33744n> entries, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            m100162b().m100200j((C33744n) it.next());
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
        return new b(this, C36200b.f138857a.m108265a());
    }

    /* renamed from: m */
    public final void m108270m(@NotNull C33744n entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        m100162b().mo100195e(entry);
    }
}
