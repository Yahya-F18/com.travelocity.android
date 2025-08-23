package p33;

import android.content.Context;
import com.expedia.destination.navigation.ScreenKt;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import uz2.AbstractC76863d;

/* compiled from: EGWishlistPrimerViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000eR(\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lp33/i;", "Lc53/p;", "", "onDestroy", "()V", "Landroid/content/Context;", "context", "", "deepLink", "onActionItem", "(Landroid/content/Context;Ljava/lang/String;)V", "onRefresh", "toastMessage", "createToast", "(Ljava/lang/String;)V", "getDestinationData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlaceId", "()Ljava/lang/String;", "setPlaceId", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Ln0/i1;", "Luz2/d;", "Ldn/v4;", "getWishlistDataFlow", "()Ln0/i1;", "setWishlistDataFlow", "(Ln0/i1;)V", "wishlistDataFlow", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p33.i */
/* loaded from: classes3.dex */
public interface InterfaceC59461i extends InterfaceC7551p {
    void createToast(@NotNull String toastMessage);

    Object getDestinationData(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC53449i1<AbstractC76863d<DestinationWishListResponse>> getWishlistDataFlow();

    void onActionItem(@NotNull Context context, @NotNull String deepLink);

    void onDestroy();

    void onRefresh();

    void setPlaceId(@NotNull String str);
}
