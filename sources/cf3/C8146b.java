package cf3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: EGDSTeamBottomSheetModalDialogState.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "initialValue", "Lcf3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)Lcf3/a;", "search-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cf3.b */
/* loaded from: classes9.dex */
public final class C8146b {

    /* compiled from: EGDSTeamBottomSheetModalDialogState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lcf3/a;", "g", "()Lcf3/a;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: cf3.b$a */
    public static final class a extends Lambda implements Function0<C8145a> {

        /* renamed from: d */
        public final /* synthetic */ boolean f41812d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14) {
            super(0);
            this.f41812d = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C8145a invoke() {
            return new C8145a(this.f41812d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C8145a m33446a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1423193119);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1423193119, i14, -1, "com.expediagroup.egds.components.search_experience.model.rememberTeamBottomSheetModalDialogState (EGDSTeamBottomSheetModalDialogState.kt:39)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<C8145a, ?> interfaceC81233kM33445a = C8145a.INSTANCE.m33445a();
        interfaceC3048a.mo12271u(-382083157);
        boolean z15 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12274v(z14)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(z14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C8145a c8145a = (C8145a) C81225c.m256795d(objArr, interfaceC81233kM33445a, null, (Function0) objMo12199O, interfaceC3048a, 72, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c8145a;
    }
}
