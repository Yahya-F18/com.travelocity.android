package fd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingNavigateToURI;
import ql2.InterfaceC62623d;

/* compiled from: LodgingNavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012:\u0010\u000b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010RK\u0010\u000b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lfd2/e;", "Lql2/d;", "Lzx/w;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "uri", "Lke/a;", "event", "", "onActionInvoked", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "data", "b", "(Lzx/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "getOnActionInvoked", "()Lkotlin/jvm/functions/Function2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fd2.e */
/* loaded from: classes19.dex */
public final class C27008e implements InterfaceC62623d<ShoppingNavigateToURI> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, ClickStreamEventFragment, Unit> onActionInvoked;

    /* JADX WARN: Multi-variable type inference failed */
    public C27008e(@NotNull Function2<? super String, ? super ClickStreamEventFragment, Unit> onActionInvoked) {
        Intrinsics.checkNotNullParameter(onActionInvoked, "onActionInvoked");
        this.onActionInvoked = onActionInvoked;
    }

    @Override // ql2.InterfaceC62623d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo80210a(@NotNull ShoppingNavigateToURI data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Function2<String, ClickStreamEventFragment, Unit> function2 = this.onActionInvoked;
        ShoppingNavigateToURI.OnHttpURI onHttpURI = data.getResource().getOnHttpURI();
        String value = onHttpURI != null ? onHttpURI.getValue() : null;
        ShoppingNavigateToURI.Event event = data.getEvent();
        function2.invoke(value, event != null ? event.getClickStreamEventFragment() : null);
    }
}
