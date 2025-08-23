package aw2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import qr1.C62963h;

/* compiled from: TripItemCommentsAndVotes.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Law2/d;", "Law2/t;", "<init>", "()V", "", "id", "Lh1/c;", "get", "(Ljava/lang/String;)Lh1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "icons", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw2.d */
/* loaded from: classes2.dex */
public final class C5491d implements InterfaceC5560t {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f29465c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AbstractC31158c> icons = new LinkedHashMap();

    /* compiled from: TripItemCommentsAndVotes.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Law2/d$a;", "", "<init>", "()V", "", "", "tokens", "Law2/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)Law2/t;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw2.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC5560t m25255a(@NotNull List<String> tokens, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            interfaceC3048a.mo12271u(967560708);
            if (C3049b.m12463J()) {
                C3049b.m12472S(967560708, i14, -1, "com.eg.shareduicomponents.trips.tripItems.TripIconProviderImpl.Companion.initialize (TripItemCommentsAndVotes.kt:159)");
            }
            C5491d c5491d = new C5491d();
            for (String str : tokens) {
                Integer numM195972m = C62963h.m195972m(str, "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12271u(1875068720);
                if (numM195972m != null) {
                    c5491d.icons.put(str, C71326e.m223049c(numM195972m.intValue(), interfaceC3048a, 0));
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c5491d;
        }

        public Companion() {
        }
    }

    @Override // aw2.InterfaceC5560t
    public AbstractC31158c get(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return this.icons.get(id4);
    }
}
