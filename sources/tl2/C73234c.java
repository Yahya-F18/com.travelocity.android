package tl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingNavigateToURI;
import ql2.InterfaceC62623d;

/* compiled from: SectionGroupNavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR%\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ltl2/c;", "Lql2/d;", "Lzx/w;", "Lkotlin/Function1;", "", "", "onActionInvoked", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "data", "b", "(Lzx/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getOnActionInvoked", "()Lkotlin/jvm/functions/Function1;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl2.c */
/* loaded from: classes2.dex */
public final class C73234c implements InterfaceC62623d<ShoppingNavigateToURI> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> onActionInvoked;

    /* JADX WARN: Multi-variable type inference failed */
    public C73234c(@NotNull Function1<? super String, Unit> onActionInvoked) {
        Intrinsics.checkNotNullParameter(onActionInvoked, "onActionInvoked");
        this.onActionInvoked = onActionInvoked;
    }

    @Override // ql2.InterfaceC62623d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo80210a(@NotNull ShoppingNavigateToURI data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Function1<String, Unit> function1 = this.onActionInvoked;
        ShoppingNavigateToURI.OnHttpURI onHttpURI = data.getResource().getOnHttpURI();
        function1.invoke(onHttpURI != null ? onHttpURI.getValue() : null);
    }
}
