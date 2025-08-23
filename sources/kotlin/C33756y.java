package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavGraphBuilder.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Li7/y;", "Li7/v;", "Li7/x;", "Li7/k0;", "provider", "", "startDestination", PlaceTypes.ROUTE, "<init>", "(Li7/k0;Ljava/lang/String;Ljava/lang/String;)V", "Li7/u;", "D", "navDestination", "", "e", "(Li7/v;)V", "destination", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Li7/u;)V", "d", "()Li7/x;", "h", "Li7/k0;", PhoneLaunchActivity.TAG, "()Li7/k0;", "", "i", "I", "startDestinationId", "j", "Ljava/lang/String;", "startDestinationRoute", "", "k", "Ljava/util/List;", "destinations", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.y */
/* loaded from: classes12.dex */
public class C33756y extends C33753v<C33755x> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C33739k0 provider;

    /* renamed from: i, reason: from kotlin metadata */
    public int startDestinationId;

    /* renamed from: j, reason: from kotlin metadata */
    public String startDestinationRoute;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<C33752u> destinations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33756y(@NotNull C33739k0 provider, @NotNull String startDestination, String str) {
        super(provider.m100177d(C33757z.class), str);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(startDestination, "startDestination");
        this.destinations = new ArrayList();
        this.provider = provider;
        this.startDestinationRoute = startDestination;
    }

    /* renamed from: c */
    public final void m100425c(@NotNull C33752u destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.destinations.add(destination);
    }

    @Override // kotlin.C33753v
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C33755x mo100406a() {
        C33755x c33755x = (C33755x) super.mo100406a();
        c33755x.m100409L(this.destinations);
        int i14 = this.startDestinationId;
        if (i14 == 0 && this.startDestinationRoute == null) {
            if (getRoute() != null) {
                throw new IllegalStateException("You must set a start destination route");
            }
            throw new IllegalStateException("You must set a start destination id");
        }
        String str = this.startDestinationRoute;
        if (str == null) {
            c33755x.m100418V(i14);
            return c33755x;
        }
        Intrinsics.m123812g(str);
        c33755x.m100419W(str);
        return c33755x;
    }

    /* renamed from: e */
    public final <D extends C33752u> void m100427e(@NotNull C33753v<? extends D> navDestination) {
        Intrinsics.checkNotNullParameter(navDestination, "navDestination");
        this.destinations.add(navDestination.mo100406a());
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final C33739k0 getProvider() {
        return this.provider;
    }
}
