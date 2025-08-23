package j03;

import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j03.CreateSocialSessionMutation;
import j03.IdentityFormSubmitMutation;
import j03.IdentityLayoutQuery;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n03.InterfaceC53528b;
import org.jetbrains.annotations.NotNull;
import t03.AbstractC71317s;
import t03.ULMigrationInputs;
import t03.ULRefreshResult;
import v03.InterfaceC77001g;
import v03.InterfaceC77010p;
import x03.EnumC81292f2;
import x03.EnumC81306i1;
import x03.EnumC81326m1;
import x03.IdentityAccountTakeOverInput;
import x03.IdentitySocialInput;
import x03.OpenIdConnectInput;

/* compiled from: NetworkingModule.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J0\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H¦@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJZ\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010H¦@¢\u0006\u0004\b\u001b\u0010\u001cJ$\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"H¦@¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\rH&¢\u0006\u0004\b%\u0010&J4\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00070\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H¦@¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0016\u00107\u001a\u0004\u0018\u0001048&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, m122960d2 = {"Lj03/e;", "", "Lx03/i1;", "layout", "Lt03/o;", "ulMigrationInputs", "Law3/i;", "Lt03/s;", "Lj03/c$b;", "e", "(Lx03/i1;Lt03/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln03/b;", "networkingEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln03/b;)V", "", "context", "", "inputIds", "", "Lx03/p0;", "atoActions", "Lx03/b2;", "socialInput", "migrationContext", "Lj03/b$b;", "d", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lx03/b2;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lx03/i1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "experience", PhoneLaunchActivity.TAG, "(Lx03/i1;)Lt03/s;", "Lt03/r;", "refreshSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "()V", "Lx03/f2;", "identitySocialType", "Lx03/e3;", "openIdConnectInput", "Lx03/m1;", "identityLoginType", "Lj03/a$c;", "i", "(Lx03/f2;Lx03/e3;Lx03/m1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv03/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv03/g;", "contextInputProvider", "Lv03/p;", "h", "()Lv03/p;", "pageLocationProvider", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j03.e */
/* loaded from: classes3.dex */
public interface InterfaceC35906e {
    @NotNull
    /* renamed from: a */
    InterfaceC77001g mo107331a();

    /* renamed from: b */
    void mo107332b();

    /* renamed from: c */
    void mo107333c(@NotNull InterfaceC53528b networkingEvent);

    /* renamed from: d */
    Object mo107334d(@NotNull String str, @NotNull Map<String, String> map, @NotNull List<IdentityAccountTakeOverInput> list, IdentitySocialInput identitySocialInput, String str2, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC71317s<IdentityFormSubmitMutation.Data>>> continuation);

    /* renamed from: e */
    Object mo107335e(@NotNull EnumC81306i1 enumC81306i1, ULMigrationInputs uLMigrationInputs, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC71317s<IdentityLayoutQuery.Data>>> continuation);

    /* renamed from: f */
    AbstractC71317s<IdentityLayoutQuery.Data> mo107336f(@NotNull EnumC81306i1 experience);

    /* renamed from: g */
    Object mo107337g(@NotNull EnumC81306i1 enumC81306i1, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC71317s<IdentityLayoutQuery.Data>>> continuation);

    /* renamed from: h */
    InterfaceC77010p mo107338h();

    /* renamed from: i */
    Object mo107339i(@NotNull EnumC81292f2 enumC81292f2, @NotNull OpenIdConnectInput openIdConnectInput, @NotNull EnumC81326m1 enumC81326m1, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC71317s<CreateSocialSessionMutation.Data>>> continuation);

    Object refreshSession(@NotNull Continuation<? super ULRefreshResult> continuation);
}
