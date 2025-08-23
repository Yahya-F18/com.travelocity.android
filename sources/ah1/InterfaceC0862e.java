package ah1;

import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: ChoreographyManager.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\bJ3\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lah1/e;", "", "Law3/s0;", "Luz2/d;", "state", "", "componentTag", "Lah1/f;", "b", "(Law3/s0;Ljava/lang/String;)Law3/s0;", "Lah1/e$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lah1/e$b;)V", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.e */
/* loaded from: classes14.dex */
public interface InterfaceC0862e {

    /* compiled from: ChoreographyManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.e$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ InterfaceC5625s0 m2725a(InterfaceC0862e interfaceC0862e, InterfaceC5625s0 interfaceC5625s0, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            return interfaceC0862e.mo2709b(interfaceC5625s0, str);
        }
    }

    /* compiled from: ChoreographyManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lah1/e$b;", "", "", "onQueueEmpty", "()V", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.e$b */
    public interface b {
        void onQueueEmpty();
    }

    /* renamed from: a */
    void mo2708a(@NotNull b listener);

    @NotNull
    /* renamed from: b */
    InterfaceC5625s0<EnumC0863f> mo2709b(@NotNull InterfaceC5625s0<? extends AbstractC76863d<?>> state, String componentTag);
}
