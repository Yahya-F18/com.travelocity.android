package wt2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;
import t50.TripsUiLinkAction;
import wt2.InterfaceC80868c;
import x60.TripsUILinkAction;

/* compiled from: TripsNavigationAction.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\b*\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lwt2/b;", "navigator", "Lkotlin/Function0;", "", "content", "d", "(Lwt2/b;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lke/s3;", "Lwt2/c;", "h", "(Lke/s3;)Lwt2/c;", "Lx60/s1;", "j", "(Lx60/s1;)Lwt2/c;", "Lt50/h5;", "i", "(Lt50/h5;)Lwt2/c;", "Lmd0/uq4;", "", "g", "(Lmd0/uq4;)Z", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", PhoneLaunchActivity.TAG, "()Ln0/u1;", "LocalTripsNavigationProvider", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wt2.f */
/* loaded from: classes2.dex */
public final class C80871f {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC80867b> f334084a = C53482q.m167588d(null, new Function0() { // from class: wt2.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C80871f.m255872c();
        }
    }, 1, null);

    /* renamed from: c */
    public static final InterfaceC80867b m255872c() {
        throw new IllegalStateException("Could not find a navigator");
    }

    /* renamed from: d */
    public static final void m255873d(@NotNull final InterfaceC80867b navigator, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-794100168);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(navigator) : interfaceC3048aMo12172C.mo12203Q(navigator) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-794100168, i15, -1, "com.eg.shareduicomponents.trips.common.navigation.ProvideTripsNavigation (TripsNavigationAction.kt:41)");
            }
            C53482q.m167585a(f334084a.m167645d(navigator), content, interfaceC3048aMo12172C, (i15 & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wt2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80871f.m255874e(navigator, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m255874e(InterfaceC80867b interfaceC80867b, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m255873d(interfaceC80867b, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<InterfaceC80867b> m255875f() {
        return f334084a;
    }

    /* renamed from: g */
    public static final boolean m255876g(@NotNull uq4 uq4Var) {
        Intrinsics.checkNotNullParameter(uq4Var, "<this>");
        return uq4Var == uq4.f202406g;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC80868c m255877h(@NotNull UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "<this>");
        return new InterfaceC80868c.e(uiLinkAction.getResource().getUri().getValue(), m255876g(uiLinkAction.getTarget()), false, false, false, 28, null);
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC80868c m255878i(@NotNull TripsUiLinkAction tripsUiLinkAction) {
        Intrinsics.checkNotNullParameter(tripsUiLinkAction, "<this>");
        return new InterfaceC80868c.e(tripsUiLinkAction.getResource().getUri().getValue(), m255876g(tripsUiLinkAction.getTarget()), false, false, false, 28, null);
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC80868c m255879j(@NotNull TripsUILinkAction tripsUILinkAction) {
        Intrinsics.checkNotNullParameter(tripsUILinkAction, "<this>");
        return new InterfaceC80868c.e(tripsUILinkAction.getResource().getUri().getValue(), m255876g(tripsUILinkAction.getTarget()), false, false, false, 28, null);
    }
}
