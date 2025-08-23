package qw1;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import cy.UniversalProfileCompletenessQuery;
import kotlin.Metadata;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.ku4;
import org.jetbrains.annotations.NotNull;
import p222ey.ProfileCompletenessButton;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: ProfileCompletenessViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J;\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lqw1/u;", "", "Lma/y0;", "Lcy/c$c;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "isForced", "", "s0", "(Lma/y0;Lwz2/a;Luz2/f;Z)V", "Ley/i$a;", "action", "Lmd0/ku4;", "promptType", "Lmd0/qu4;", "universalProfileContextInput", "Lmd0/nt4;", "universalProfileClientInfoInput", "Lmd0/u40;", "contextInput", "c3", "(Ley/i$a;Lmd0/ku4;Lmd0/qu4;Lmd0/nt4;Lmd0/u40;)V", "Law3/s0;", "Lqw1/t;", "getState", "()Law3/s0;", "state", "Law3/i0;", "", "w1", "()Law3/i0;", "profileCompletenessToastMessages", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw1.u */
/* loaded from: classes18.dex */
public interface InterfaceC63274u {

    /* compiled from: ProfileCompletenessViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qw1.u$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m196744a(InterfaceC63274u interfaceC63274u, InterfaceC46510y0 interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshData");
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
            interfaceC63274u.mo196742s0(interfaceC46510y0, enumC81214a, enumC76865f, z14);
        }
    }

    /* renamed from: c3 */
    void mo196741c3(@NotNull ProfileCompletenessButton.Action action, @NotNull ku4 promptType, @NotNull UniversalProfileContextInput universalProfileContextInput, @NotNull UniversalProfileClientInfoInput universalProfileClientInfoInput, @NotNull ContextInput contextInput);

    @NotNull
    InterfaceC5625s0<ProfileCompletenessState> getState();

    /* renamed from: s0 */
    void mo196742s0(@NotNull InterfaceC46510y0<UniversalProfileCompletenessQuery.Data> query, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced);

    @NotNull
    /* renamed from: w1 */
    InterfaceC5605i0<String> mo196743w1();
}
