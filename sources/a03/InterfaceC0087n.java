package a03;

import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import kotlin.Deprecated;
import kotlin.Metadata;
import ma.InterfaceC46510y0;
import ma.InterfaceC46510y0.a;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: SharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J;\u0010\r\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0011\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"La03/n;", "Lma/y0$a;", "D", "", "Lma/y0;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "isForced", "", "L2", "(Lma/y0;Lwz2/a;Luz2/f;Z)V", "Lbk0/d;", "viewMetaData", "w", "(Lma/y0;Lwz2/a;Luz2/f;ZLbk0/d;)V", "Law3/s0;", "Luz2/d;", "getState", "()Law3/s0;", "state", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a03.n */
/* loaded from: classes2.dex */
public interface InterfaceC0087n<D extends InterfaceC46510y0.a> {

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a03.n$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m243a(InterfaceC0087n interfaceC0087n, InterfaceC46510y0 interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getData");
            }
            if ((i14 & 2) != 0) {
                enumC81214a = EnumC81214a.f335354d;
            }
            if ((i14 & 4) != 0) {
                enumC76865f = EnumC76865f.f311913e;
            }
            if ((i14 & 8) != 0) {
                z14 = true;
            }
            interfaceC0087n.mo241L2(interfaceC46510y0, enumC81214a, enumC76865f, z14);
        }

        /* renamed from: b */
        public static /* synthetic */ void m244b(InterfaceC0087n interfaceC0087n, InterfaceC46510y0 interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, ViewMetadata c6673d, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getData");
            }
            if ((i14 & 2) != 0) {
                enumC81214a = EnumC81214a.f335354d;
            }
            EnumC81214a enumC81214a2 = enumC81214a;
            if ((i14 & 4) != 0) {
                enumC76865f = EnumC76865f.f311913e;
            }
            EnumC76865f enumC76865f2 = enumC76865f;
            if ((i14 & 8) != 0) {
                z14 = true;
            }
            boolean z15 = z14;
            if ((i14 & 16) != 0) {
                c6673d = null;
            }
            interfaceC0087n.mo242w(interfaceC46510y0, enumC81214a2, enumC76865f2, z15, c6673d);
        }
    }

    @Deprecated
    /* renamed from: L2 */
    void mo241L2(@NotNull InterfaceC46510y0<D> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced);

    @NotNull
    InterfaceC5625s0<AbstractC76863d<D>> getState();

    /* renamed from: w */
    void mo242w(@NotNull InterfaceC46510y0<D> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced, ViewMetadata viewMetaData);
}
