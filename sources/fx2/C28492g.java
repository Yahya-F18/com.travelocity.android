package fx2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ex2.TypeaheadData;
import fx2.C28492g;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import tz2.InterfaceC74590v;

/* compiled from: TypeaheadViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lfx2/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fx2.g */
/* loaded from: classes2.dex */
public final class C28492g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TypeaheadViewModelFactory.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lfx2/g$a;", "", "<init>", "()V", "Lex2/l;", "typeaheadData", "Ltz2/v;", "tracking", "Lmd0/u40;", "contextInput", "Lkotlin/Function1;", "", "", "drawableFinder", "Lfx2/e;", "b", "(Lex2/l;Ltz2/v;Lmd0/u40;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lfx2/e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fx2.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static final C28490e m84894c(TypeaheadData typeaheadData, InterfaceC74590v interfaceC74590v, ContextInput contextInput, Function1 function1) {
            return new C28490e(typeaheadData, interfaceC74590v, contextInput, function1);
        }

        @NotNull
        /* renamed from: b */
        public final C28490e m84895b(@NotNull final TypeaheadData typeaheadData, @NotNull final InterfaceC74590v tracking, @NotNull final ContextInput contextInput, @NotNull final Function1<? super String, Integer> drawableFinder, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
            Intrinsics.checkNotNullParameter(tracking, "tracking");
            Intrinsics.checkNotNullParameter(contextInput, "contextInput");
            Intrinsics.checkNotNullParameter(drawableFinder, "drawableFinder");
            interfaceC3048a.mo12271u(2117554270);
            if (C3049b.m12463J()) {
                C3049b.m12472S(2117554270, i14, -1, "com.eg.shareduicomponents.trips.typeahead.viewmodel.TypeaheadViewModelFactory.Companion.createSaveableVM (TypeaheadViewModelFactory.kt:17)");
            }
            Object[] objArr = {typeaheadData};
            C28493h c28493h = new C28493h(typeaheadData, tracking, contextInput, drawableFinder);
            interfaceC3048a.mo12271u(1081500708);
            boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12203Q(typeaheadData)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(contextInput) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(drawableFinder)) || (i14 & 3072) == 2048);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fx2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28492g.Companion.m84894c(typeaheadData, tracking, contextInput, drawableFinder);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C28490e c28490e = (C28490e) C81225c.m256795d(objArr, c28493h, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c28490e;
        }

        public Companion() {
        }
    }
}
