package pb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingNavigateToURI;
import ql2.InterfaceC62623d;

/* compiled from: ShoppingBannerLinkNavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B,\u0012#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR4\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lpb2/t;", "Lql2/d;", "Lzx/w;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "shoppingNavigateToURI", "", "onActionInvoked", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "data", "b", "(Lzx/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getOnActionInvoked", "()Lkotlin/jvm/functions/Function1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pb2.t */
/* loaded from: classes19.dex */
public final class C59846t implements InterfaceC62623d<ShoppingNavigateToURI> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<ShoppingNavigateToURI, Unit> onActionInvoked;

    /* JADX WARN: Multi-variable type inference failed */
    public C59846t(@NotNull Function1<? super ShoppingNavigateToURI, Unit> onActionInvoked) {
        Intrinsics.checkNotNullParameter(onActionInvoked, "onActionInvoked");
        this.onActionInvoked = onActionInvoked;
    }

    @Override // ql2.InterfaceC62623d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo80210a(@NotNull ShoppingNavigateToURI data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.onActionInvoked.invoke(data);
    }
}
